package actuators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AirConditionerTest {
    @Test
    public void testCalculatePower() {
        AirConditioner ac = new AirConditioner();
        double power = ac.calculatePower(30.0);
        assertTrue(power >= 0 && power <= 1000, "Power should be within range");
    }
} 