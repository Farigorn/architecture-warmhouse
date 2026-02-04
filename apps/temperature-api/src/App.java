import com.sun.net.httpserver.HttpServer;
import controller.TemperatureHandler;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {
    private static final int PORT = 8081;

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);

        server.createContext("/temperature", new TemperatureHandler());
        server.createContext("/health", exchange -> {
            byte[] body = "OK".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "text/plain; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });

        server.setExecutor(null);
        System.out.println("temperature-api started on port " + PORT);
        server.start();
    }
}
