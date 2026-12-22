import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {
    public static void main(String[] args) throws Exception {
        int port = 9002;
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/", exchange -> {
            String query = exchange.getRequestURI().getRawQuery();
            boolean valid = query == null || query.matches("qty=([1-9]|10)");
            int quantity = valid && query != null ? Integer.parseInt(query.substring(4)) : 1;
            String page = """
                <!doctype html>
                <html lang="en"><meta charset="utf-8">
                <meta name="viewport" content="width=device-width,initial-scale=1">
                <title>Coffee counter</title>
                <style>
                body{background:#141826;color:#fff;font:17px system-ui;display:grid;place-items:center;min-height:95vh}
                main{background:#21273a;padding:clamp(20px,5vw,48px);border-radius:24px;width:min(380px,75vw)}
                small,strong{color:#86e1bc}small{letter-spacing:2px}h1{letter-spacing:-1px}
                form,p{display:flex;align-items:center;justify-content:space-between;gap:10px;flex-wrap:wrap}
                input,button{padding:12px;border:none;border-radius:9px;font:inherit}
                button{background:#86e1bc;cursor:pointer;font-weight:bold}
                section{border-top:1px dashed #8992a6;margin-top:30px}strong{font-size:30px}
                </style>
                <main><small>JAVA / NGINX</small><h1>Coffee counter</h1>
                <p>Iced latte <span>₹145 each</span></p>
                <form method="get"><label>Quantity <input type="number" name="qty" min="1" max="10" required value="%d"></label>
                <button>Calculate</button></form>
                <section><p>Estimated total <strong>%s</strong></p></section>
                Demo only · No payment or order</main></html>
                """.formatted(quantity, valid ? "₹" + quantity * 145 : "Choose 1–10");
            byte[] body = page.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(valid ? 200 : 400, body.length);
            try (var out = exchange.getResponseBody()) { out.write(body); }
        });
        server.start();
        System.out.println("Open http://127.0.0.1:" + port + "/");
    }
}
