package util;

import domain.TemperatureReading;

public class JsonUtil {

    private JsonUtil() {}

    public static String temperature(TemperatureReading r) {
        return "{"
                + "\"sensorId\":\"" + esc(r.sensorId()) + "\","
                + "\"location\":\"" + esc(r.location()) + "\","
                + "\"value\":" + r.temperature() + ","
                + "\"unit\":\"" + esc(r.unit()) + "\","
                + "\"timestamp\":\"" + esc(r.timestamp()) + "\""
                + "}";
    }

    public static String error(String message) {
        return "{\"error\":\"" + esc(message) + "\"}";
    }

    private static String esc(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
