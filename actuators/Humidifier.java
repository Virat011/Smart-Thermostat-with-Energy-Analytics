package actuators;

public class Humidifier {
    private final double desiredHumidity = 50.0;
    public double calculatePower(double currentHumidity) {
        double diff = Math.abs(currentHumidity - desiredHumidity);
        double power = (diff / 1.0) * 25;
        return Math.min(300.0, Math.round(power * 10.0) / 10.0);
    }
} 