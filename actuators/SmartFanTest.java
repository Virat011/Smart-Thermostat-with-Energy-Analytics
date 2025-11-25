package actuators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SmartFanTest {
    @Test
    public void testCalculatePower() {
        SmartFan fan = new SmartFan();
        assertEquals(60.0, fan.calculatePower(30.0), 0.01);
        assertEquals(0.0, fan.calculatePower(25.0), 0.01);
    }
} 