import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;

public class QuizServer {
    public static void main(String[] args) throws IOException {
        int port = 80;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", (HttpExchange exchange) -> {
            Path filePath = Path.of("index.html");
            if (!Files.exists(filePath)) {
                String msg = "Error: index.html not found in the same folder as QuizServer.java";
                exchange.sendResponseHeaders(404, msg.getBytes().length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(msg.getBytes());
                }
                return;
            }

            byte[] response = Files.readAllBytes(filePath);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        });

        server.setExecutor(null);
        server.start();
        System.out.println("Online Quiz App is running at: http://online-quiz");
        System.out.println("Press Ctrl+C in the terminal to stop the server.");
    }
}
