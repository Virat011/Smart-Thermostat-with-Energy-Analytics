package actuators;

public class SmartFan {
    public double calculatePower(double temp) {
        return (temp > 26.0) ? 60.0 : 0.0;
    }
} 