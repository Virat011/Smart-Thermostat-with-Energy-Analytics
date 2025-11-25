package actuators;

import ui.ThermostatDisplay;

public class SecondaryAirConditioner extends AirConditioner {
    @Override
    public double calculatePower(double currentTemp) {
        double tempDiff = Math.abs(currentTemp - getDesiredTemp());
        double power = (tempDiff / 1.0) * 60;
        return Math.min(750.0, Math.round(power * 10.0) / 10.0);
    }
    @Override
    public double getDesiredTemp() {
        return ThermostatDisplay.getDesiredTempControl();
    }
} 