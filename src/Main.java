import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;

public class Main {
public static void main(String[] args) throws Exception {
HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
server.createContext("/", exchange -> {
String path = exchange.getRequestURI().getPath();
if (path.equals("/")) {
path = "/index.html";
}
File file = new File("web" + path);
if (!file.exists()) {
send(exchange, "Not found");
return;
}
String type = "text/html";
if (path.endsWith(".css")) {
type = "text/css";
}
if (path.endsWith(".js")) {
type = "text/javascript";
}
byte[] data = Files.readAllBytes(file.toPath());
exchange.getResponseHeaders().set("Content-Type", type);
exchange.sendResponseHeaders(200, data.length);
OutputStream out = exchange.getResponseBody();
out.write(data);
out.close();
});
server.createContext("/check", exchange -> {
String text = new String(exchange.getRequestBody().readAllBytes());
String answer = NoticeHelper.makeChecklist(text);
saveNotice(text, answer);
send(exchange, answer);
});
server.start();
System.out.println("App started: http://localhost:8080");
try {
Desktop.getDesktop().browse(new URI("http://localhost:8080"));
} catch (Exception e) {
System.out.println("Open http://localhost:8080 in your browser");
}
}
static void send(HttpExchange exchange, String answer) throws IOException {
byte[] data = answer.getBytes("UTF-8");
exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
exchange.sendResponseHeaders(200, data.length);
OutputStream out = exchange.getResponseBody();
out.write(data);
out.close();
}
static void saveNotice(String text, String answer) {
try {
File folder = new File("data");
folder.mkdirs();
String entry = text + "\n" + answer + "\n---\n";
Files.write(new File(folder, "notices.txt").toPath(), entry.getBytes("UTF-8"), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
} catch (Exception e) {
System.out.println("Could not save notice");
}
}
}
