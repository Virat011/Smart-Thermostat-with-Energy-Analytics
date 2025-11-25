package ui;

import sensors.TemperatureSensor;
import sensors.HumidityCalculator;
import actuators.AirConditioner;
import actuators.Humidifier;
import actuators.SmartFan;
import actuators.Heater;
import utils.ElectricityBill;

import javax.swing.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class ThermostatDisplay {
    public static boolean isWindowOpenControl() {
        return ThermostatDashboard.windowOpenControl;
    }
    public static double getDesiredTempControl() {
        return ThermostatDashboard.desiredTempControl;
    }
    public static int getSimulationSpeedMs() {
        return ThermostatDashboard.simulationSpeedMs;
    }
    private TemperatureSensor sensor;
    private AirConditioner ac;
    private AirConditioner secondaryAC;
    private final HumidityCalculator humidityCalculator;
    private final Humidifier humidifier;
    private SmartFan smartFan;
    private Heater heater;
    private ElectricityBill bill;
    private boolean windowOpen;
    private int totalRuntimeSeconds = 0;

    public void incrementRuntimeSeconds(int seconds) {
        this.totalRuntimeSeconds += seconds;
    }
    public void setTotalRuntimeSeconds(int seconds) {
        this.totalRuntimeSeconds = seconds;
    }
    public void addToTotalRuntimeSeconds(int seconds) {
        this.totalRuntimeSeconds += seconds;
    }
    public void updateTotalRuntimeSeconds(int seconds) {
        this.totalRuntimeSeconds = seconds;
    }
    protected void incrementTotalRuntimeSeconds(int seconds) {
        this.totalRuntimeSeconds += seconds;
    }
    public ThermostatDisplay(TemperatureSensor sensor, AirConditioner ac, AirConditioner secondaryAC,
                             HumidityCalculator humidityCalculator, Humidifier humidifier, SmartFan smartFan,
                             Heater heater, ElectricityBill bill, boolean windowOpen) {
        this.sensor = sensor;
        this.ac = ac;
        this.secondaryAC = secondaryAC;
        this.humidityCalculator = humidityCalculator;
        this.humidifier = humidifier;
        this.smartFan = smartFan;
        this.heater = heater;
        this.bill = bill;
        this.windowOpen = windowOpen;
    }
    public SimulationResult calculateSimulation() {
        Random rand = new Random();
        int people = rand.nextInt(21);
        double temp = sensor.getTemperature() + (people * 1);
        if (windowOpen) temp -= 1.5;
        if (temp > 45.0) temp = rand.nextInt(40);
        double baseHumidity = humidityCalculator.getHumidity();
        double humidity = baseHumidity + (people * 0.1);
        double desiredTemp = ThermostatDisplay.getDesiredTempControl();
        double tempDiff = temp - desiredTemp;
        double acPower = 0.0;
        double secondaryACPower = 0.0;
        double heaterPower = 0.0;
        if (tempDiff > 0) {
            acPower = (people == 0) ? 0.0 : ac.calculatePower(temp);
            secondaryACPower = (people > 10) ? secondaryAC.calculatePower(temp) : 0.0;
            heaterPower = 0.0;
        } else {
            acPower = 0.0;
            secondaryACPower = 0.0;
            heaterPower = heater.calculatePower(temp);
        }
        double humidifierPower = humidifier.calculatePower(humidity);
        double fanPower = (people >= 6) ? smartFan.calculatePower(temp) : 0.0;
        temp += heaterPower / 600.0;
        double totalPower = acPower + secondaryACPower + humidifierPower + fanPower + heaterPower;
        return new SimulationResult(people, temp, humidity, acPower, secondaryACPower, humidifierPower, fanPower, heaterPower, totalPower);
    }
    protected void displayOutput(SimulationResult result) {
        SwingUtilities.invokeLater(() -> {
            System.out.println("People in room: " + result.people);
            if (result.people == 0) {
                System.out.println("⚠️ Warning: No one is in the room. AC is off.");
            }
            System.out.println("Current Room Temperature: " + result.temp + " °C");
            System.out.println("Primary AC Power Consumption: " + result.acPower + " W");
            System.out.println("Secondary AC Power Consumption: " + result.secondaryACPower + " W");
            System.out.println("Current Room Humidity: " + result.humidity + " %");
            System.out.println("Humidifier Power Consumption: " + result.humidifierPower + " W");
            System.out.println("Smart Fan Power Consumption: " + result.fanPower + " W");
            System.out.println("Heater Power Consumption: " + result.heaterPower + " W");
            String warning = "";
            if (result.temp > ThermostatDashboard.desiredTempControl) {
                warning = "🔥 ALERT: Room is overheating!";
            } else if (result.people == 0) {
                warning = "⚠️ No one is in the room. AC is off.";
            } else if (result.totalPower > 2500) {
                warning = "💡 Tip: Reduce room temp by 1°C to save ~7% energy.";
            }
            if (totalRuntimeSeconds > 86400) {
                System.out.println("🛠️ Maintenance Alert: AC runtime exceeded 24 hours.");
            }
            bill.displayBill();
            if (result.people > 0) {
                double totalKWh = result.totalPower * 3 / 3600000.0;
                double perPersonKWh = totalKWh / result.people;
                System.out.println("Energy used per person: " + Math.round(perPersonKWh * 100000.0) / 100000.0 + " kWh");
            }
            if (result.totalPower > 2500) {
                System.out.println("💡 Tip: Reduce room temp by 1°C to save ~7% energy.");
            }
            int time = totalRuntimeSeconds;
            ThermostatDashboard.updateData(time, result.temp, result.humidity, result.totalPower);
            ThermostatDashboard.updateLiveValues(
                result.temp, result.humidity, result.totalPower, result.people,
                result.acPower, result.heaterPower, result.fanPower, result.humidifierPower,
                bill.getTotalCost(), warning
            );
            System.out.println("----------------------------");
        });
    }
    protected void logToFile(SimulationResult result) {
        try {
            File logFile = new File("thermostat_log.txt");
            if (!logFile.exists()) {
                logFile.createNewFile();
            }
            try (FileWriter fw = new FileWriter(logFile, true)) {
                fw.write("People in room: " + result.people + "\n");
                fw.write("Current Room Temperature: " + result.temp + " °C\n");
                fw.write("AC Power Consumption: " + result.acPower + " W\n");
                fw.write("Secondary AC Power Consumption: " + result.secondaryACPower + " W\n");
                fw.write("Current Room Humidity: " + result.humidity + " %\n");
                fw.write("Humidifier Power Consumption: " + result.humidifierPower + " W\n");
                fw.write("Smart Fan Power Consumption: " + result.fanPower + " W\n");
                fw.write("Heater Power Consumption: " + result.heaterPower + " W\n");
                fw.write("Total Electricity Cost: $" + bill.getTotalCost() + "\n");
                fw.write("----------------------------\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void startDisplay() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                totalRuntimeSeconds += 3;
                SimulationResult result = calculateSimulation();
                bill.addConsumption(result.totalPower, 3);
                displayOutput(result);
                logToFile(result);
            }
        }, 0, 3000);
    }
    public void stopDisplay() {
        // Placeholder for stopping the display logic
    }
    public static class SimulationResult {
        public int people;
        public double temp, humidity, acPower, secondaryACPower, humidifierPower, fanPower, heaterPower, totalPower;
        public SimulationResult(int people, double temp, double humidity, double acPower, double secondaryACPower,
                         double humidifierPower, double fanPower, double heaterPower, double totalPower) {
            this.people = people;
            this.temp = temp;
            this.humidity = humidity;
            this.acPower = acPower;
            this.secondaryACPower = secondaryACPower;
            this.humidifierPower = humidifierPower;
            this.fanPower = fanPower;
            this.heaterPower = heaterPower;
            this.totalPower = totalPower;
        }
    }
} 