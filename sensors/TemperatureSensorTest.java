package sensors;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class TemperatureSensorTest {
    @Test
    public void testTemperatureFluctuation() {
        TemperatureSensor sensor = new TemperatureSensor(25.0);
        double temp1 = sensor.getTemperature();
        double temp2 = sensor.getTemperature();
        assertNotEquals(temp1, temp2, "Temperature should fluctuate");
    }
} 