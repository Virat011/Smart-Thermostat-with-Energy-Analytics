package actuators;

import ui.ThermostatDisplay;

public class AirConditioner {
    private static final int AC_POWER_PER_DEGREE = 80;
    public double getDesiredTemp() {
        return ThermostatDisplay.getDesiredTempControl();
    }
    public double calculatePower(double currentTemp) {
        double tempDiff = Math.abs(currentTemp - getDesiredTemp());
        double power = (tempDiff / 1.0) * AC_POWER_PER_DEGREE;
        return Math.min(1000.0, Math.round(power * 10.0) / 10.0);
    }
} 