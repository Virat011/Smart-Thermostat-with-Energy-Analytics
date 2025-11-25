package utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ElectricityBillTest {
    @Test
    public void testAddConsumptionAndCost() {
        ElectricityBill bill = new ElectricityBill();
        bill.addConsumption(1000, 3600); // 1 kWh
        assertEquals(8.0, bill.getTotalCost(), 0.01);
    }
} 