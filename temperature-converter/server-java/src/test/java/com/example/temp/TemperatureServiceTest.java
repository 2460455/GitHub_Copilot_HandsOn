
package com.example.temp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TemperatureServiceTest {
    @Test
    void convertsCtoF() {
        TemperatureService svc = new TemperatureService();
        assertEquals(32.0, svc.convert(0, "C", "F"), 1e-9);
    }
    @Test
    void convertsFtoK() {
        TemperatureService svc = new TemperatureService();
        assertEquals(255.372, svc.convert(0, "F", "K"), 1e-3);
    }
    @Test
    void invalidUnitThrows() {
        TemperatureService svc = new TemperatureService();
        assertThrows(IllegalArgumentException.class, () -> svc.convert(0, "X", "C"));
    }
}
