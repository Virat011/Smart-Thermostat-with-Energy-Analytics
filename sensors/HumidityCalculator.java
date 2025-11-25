package sensors;

import java.util.Random;

public class HumidityCalculator {
    private double humidity;
    private Random random;
    public HumidityCalculator(double baseHumidity) {
        random = new Random();
        humidity = baseHumidity;
    }
    public double getHumidity() {
        double change = (random.nextDouble() * 30) - 15;
        humidity += change;
        return Math.round(humidity * 10.0) / 10.0;
    }
    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }
} 