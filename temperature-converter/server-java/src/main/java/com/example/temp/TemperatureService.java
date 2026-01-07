
package com.example.temp;

import org.springframework.stereotype.Service;

@Service
public class TemperatureService {
    public double convert(double value, String from, String to) {
        String f = from.toUpperCase();
        String t = to.toUpperCase();
        double celsius;
        switch (f) {
            case "C": celsius = value; break;
            case "F": celsius = (value - 32) * 5.0/9.0; break;
            case "K": celsius = value - 273.15; break;
            default: throw new IllegalArgumentException("Unsupported 'from' unit: " + from);
        }
        switch (t) {
            case "C": return celsius;
            case "F": return celsius * 9.0/5.0 + 32;
            case "K": return celsius + 273.15;
            default: throw new IllegalArgumentException("Unsupported 'to' unit: " + to);
        }
    }
}
