package actuators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HeaterTest {
    @Test
    public void testCalculatePower() {
        Heater heater = new Heater();
        double power = heater.calculatePower(15.0);
        assertTrue(power > 0, "Heater should use power below desired temp");
        assertEquals(0.0, heater.calculatePower(21.0), 0.01, "No power at or above desired temp");
    }
} 