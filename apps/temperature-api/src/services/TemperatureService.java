package services;

import domain.TemperatureReading;

import java.time.Instant;
import java.util.Random;

public class TemperatureService {

    private final Random rnd = new Random();


    public TemperatureReading randomReading(String location, String sensorId) {
        double value = 16.0 + (12.0 * rnd.nextDouble());
        double rounded = Math.round(value * 10.0) / 10.0;
        return new TemperatureReading(sensorId, location, rounded, "C", Instant.now().toString());
    }
}
