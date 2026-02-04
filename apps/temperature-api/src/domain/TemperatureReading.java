package domain;

public record TemperatureReading(String sensorId,
                                 String location,
                                 double temperature,
                                 String unit,
                                 String timestamp
) {
}
