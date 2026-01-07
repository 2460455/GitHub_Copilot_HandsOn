
package com.example.temp;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/temperature")
public class TemperatureController {
    private final TemperatureService service;
    public TemperatureController(TemperatureService service) { this.service = service; }

    @GetMapping("/convert")
    public ConversionResponse convert(@RequestParam double value,
                                      @RequestParam String from,
                                      @RequestParam String to) {
        double result = service.convert(value, from, to);
        return new ConversionResponse(value, from.toUpperCase(), to.toUpperCase(), result);
    }

    record ConversionResponse(double input, String from, String to, double output) {}
}
