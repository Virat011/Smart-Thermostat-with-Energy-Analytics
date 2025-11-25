package actuators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HumidifierTest {
    @Test
    public void testCalculatePower() {
        Humidifier humidifier = new Humidifier();
        double power = humidifier.calculatePower(30.0);
        assertTrue(power > 0, "Should use power if humidity is far from desired");
        assertTrue(power <= 300.0, "Power should not exceed 300W");
    }
} 