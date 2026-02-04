package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import controller.http.QueryParams;
import domain.LocationSensorResolver;
import domain.TemperatureReading;
import services.TemperatureService;
import util.JsonUtil;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class TemperatureHandler implements HttpHandler {

    private final TemperatureService temperatureService = new TemperatureService();
    private final LocationSensorResolver resolver = new LocationSensorResolver();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            send(exchange, 405, JsonUtil.error("Method Not Allowed"));
            return;
        }

        Map<String, String> params = QueryParams.parse(exchange.getRequestURI().getRawQuery());
        String location = params.getOrDefault("location", "");
        String sensorId = params.getOrDefault("sensorId", "");

        var resolved = resolver.resolve(location, sensorId);
        TemperatureReading reading = temperatureService.randomReading(resolved.location(), resolved.sensorId());

        send(exchange, 200, JsonUtil.temperature(reading));
    }

    private void send(HttpExchange exchange, int status, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }
}
