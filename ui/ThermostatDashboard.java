package ui;

import sensors.TemperatureSensor;
import sensors.HumidityCalculator;
import actuators.AirConditioner;
import actuators.SecondaryAirConditioner;
import actuators.Humidifier;
import actuators.SmartFan;
import actuators.Heater;
import utils.ElectricityBill;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ThermostatDashboard extends JPanel {
    public static ThermostatDisplay runningDisplay = null;
    private static JLabel tempValueLabel = new JLabel("Temp: -- °C");
    private static JLabel humidityValueLabel = new JLabel("Humidity: -- %");
    private static JLabel powerValueLabel = new JLabel("Power: -- W");
    private static JLabel peopleValueLabel = new JLabel("People: --");
    private static JLabel acPowerLabel = new JLabel("AC Power: -- W");
    private static JLabel heaterPowerLabel = new JLabel("Heater Power: -- W");
    private static JLabel fanPowerLabel = new JLabel("Fan Power: -- W");
    private static JLabel humidifierPowerLabel = new JLabel("Humidifier Power: -- W");
    private static JLabel billLabel = new JLabel("Bill: $0.00");
    private static JLabel warningLabel = new JLabel("");
    private static JToggleButton beepButton;
    private static boolean beepEnabled = false;
    private JComboBox<String> monthBox;
    private JCheckBox windowCheck;
    private JButton startButton;
    private boolean simulationStarted = false;
    private static JButton stopButton;
    private static JButton resetButton;
    public static boolean windowOpenControl = false;
    public static double desiredTempControl = 21.0;
    public static int simulationSpeedMs = 3000;
    private static final List<Integer> timeData = new ArrayList<>();
    private static final List<Double> tempData = new ArrayList<>();
    private static final List<Double> humidityData = new ArrayList<>();
    private static final List<Double> powerData = new ArrayList<>();
    // ... (rest of the class implementation, including constructor, methods, and UI logic)
} 