package sensors;

import java.util.Random;

public class TemperatureSensor {
    private double temperature;
    private Random random;
    public TemperatureSensor(double baseTemp) {
        random = new Random();
        temperature = baseTemp;
    }
    public double getTemperature() {
        double change = (random.nextDouble() * 5) - 5;
        temperature += change;
        return Math.round(temperature * 5) / 10.0;
    }
    public void setTemperature(double temp) {
        this.temperature = temp;
    }
} 