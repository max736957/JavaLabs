import com.sun.net.httpserver.HttpServer;
import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
public class HelloServer {
    public static void main(String[] args) throws Exception {
        String redis = System.getenv("REDIS_URL");
        if (redis != null) {
            URI uri = URI.create(redis);
            for (int attempt = 1; ; attempt++) {
                try (Socket socket = new Socket()) {
                    socket.connect(new InetSocketAddress(uri.getHost(), uri.getPort()), 1000);
                    socket.setSoTimeout(1000);
                    socket.getOutputStream().write("PING\r\n".getBytes(StandardCharsets.US_ASCII));
                    String reply = new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine();
                    if (!"+PONG".equals(reply)) throw new IOException("Redis: " + reply);
                    System.out.println("Redis ready");
                    break;
                } catch (IOException e) {
                    if (attempt == 30) throw e;
                    Thread.sleep(1000);
                }
            }
        }
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/hello", exchange -> {
            byte[] data = "Привіт, Docker!".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
            exchange.sendResponseHeaders(200, data.length);
            try (OutputStream out = exchange.getResponseBody()) { out.write(data); }
            System.out.println("GET /hello");
        });
        server.start();
        String message = "Server started on " + port;
        System.out.println(message);
        Files.writeString(Path.of("application.log"), message + "\n");
    }
}
