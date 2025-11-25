package sensors;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HumidityCalculatorTest {
    @Test
    public void testHumidityFluctuation() {
        HumidityCalculator sensor = new HumidityCalculator(50.0);
        double h1 = sensor.getHumidity();
        double h2 = sensor.getHumidity();
        assertNotEquals(h1, h2, "Humidity should fluctuate");
    }
} 