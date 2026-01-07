
package com.example.temp;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class TemperatureControllerTest {
    @Test
    void controllerUsesService() {
        TemperatureService mockSvc = Mockito.mock(TemperatureService.class);
        Mockito.when(mockSvc.convert(100, "C", "F")).thenReturn(212.0);
        TemperatureController ctrl = new TemperatureController(mockSvc);
        TemperatureController.ConversionResponse resp = ctrl.convert(100, "C", "F");
        assertEquals(212.0, resp.output(), 1e-9);
        Mockito.verify(mockSvc).convert(100, "C", "F");
    }
}
