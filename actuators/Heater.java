package actuators;

public class Heater {
    private static final int HEATER_POWER_PER_DEGREE = 150;
    private final double desiredTemp = 21.0;
    public double calculatePower(double currentTemp) {
        if (currentTemp >= desiredTemp) return 0.0;
        double tempDiff = desiredTemp - currentTemp;
        double power = (tempDiff / 1.0) * HEATER_POWER_PER_DEGREE;
        return Math.round(power * 10.0) / 10.0;
    }
} 