package utils;

public class ElectricityBill {
    private double totalWattSeconds = 0.0;
    private final double costPerUnit = 8.0;
    public void addConsumption(double watts, int seconds) {
        totalWattSeconds += watts * seconds;
    }
    public double getTotalCost() {
        double kWh = totalWattSeconds / 3600000.0;
        return Math.round(kWh * costPerUnit * 100.0) / 100.0;
    }
    public void displayBill() {
        System.out.println("Total Electricity Cost: $" + getTotalCost());
    }
} 