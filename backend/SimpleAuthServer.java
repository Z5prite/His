import java.awt.*;import java.awt.image.BufferedImage;import java.io.IOException;import java.io.OutputStream;import java.security.Key;import java.util.HashMap;import java.util.Map;import java.util.Random;import java.util.concurrent.ConcurrentHashMap;import io.jsonwebtoken.Jwts;import io.jsonwebtoken.SignatureAlgorithm;import io.jsonwebtoken.security.Keys;import com.sun.net.httpserver.HttpServer;import com.sun.net.httpserver.HttpHandler;import com.sun.net.httpserver.HttpExchange;import com.fasterxml.jackson.databind.ObjectMapper;

public class SimpleAuthServer {

    // Memory cache for captcha information
    private static final Map<String, String> captchaCache = new ConcurrentHashMap<>();
    
    // JWT secret key
    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    
    // Captcha expiry time (milliseconds)
    private static final long CAPTCHA_EXPIRY = 15 * 60 * 1000;
    
    // JWT token expiry time (milliseconds)
    private static final long TOKEN_EXPIRY = 24 * 60 * 60 * 1000;

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new java.net.InetSocketAddress(8080), 0);
        server.createContext("/api/auth/captcha", new CaptchaHandler());
        server.createContext("/api/auth/login", new LoginHandler());
        server.setExecutor(null); // Use default thread pool
        server.start();
        System.out.println("Server started on port 8080");
    }

    static class CaptchaHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Set response headers
            exchange.getResponseHeaders().set("Content-Type", "image/jpeg");
            exchange.getResponseHeaders().set("Pragma", "no-cache");
            exchange.getResponseHeaders().set("Cache-Control", "no-cache");
            exchange.getResponseHeaders().set("Expires", "0");

            // Generate captcha
            int width = 120;
            int height = 40;
            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = image.createGraphics();

            // Set background color
            g.setColor(new Color(240, 240, 240));
            g.fillRect(0, 0, width, height);

            // Generate random captcha
            String captcha = generateRandomString(4);
            
            // Store captcha in cache
            String sessionId = exchange.getRequestHeaders().getFirst("Cookie");
            if (sessionId == null) {
                sessionId = "session_" + System.currentTimeMillis();
                exchange.getResponseHeaders().add("Set-Cookie", "JSESSIONID=" + sessionId);
            } else {
                sessionId = sessionId.split("=")[1];
            }
            captchaCache.put(sessionId, captcha);
            
            // Set font
            g.setFont(new Font("Arial", Font.BOLD, 20));

            // Generate random colors
            Random random = new Random();
            for (int i = 0; i < captcha.length(); i++) {
                g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
                g.drawString(String.valueOf(captcha.charAt(i)), 20 + i * 25, 25);
            }

            // Add interference lines
            for (int i = 0; i < 5; i++) {
                g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
                g.drawLine(random.nextInt(width), random.nextInt(height), random.nextInt(width), random.nextInt(height));
            }

            // Add noise points
            for (int i = 0; i < 30; i++) {
                g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
                g.fillOval(random.nextInt(width), random.nextInt(height), 2, 2);
            }

            g.dispose();

            // Output image
            exchange.sendResponseHeaders(200, 0);
            OutputStream os = exchange.getResponseBody();
            javax.imageio.ImageIO.write(image, "jpeg", os);
            os.flush();
            os.close();
        }
    }

    static class LoginHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Parse request body
            byte[] requestBody = exchange.getRequestBody().readAllBytes();
            ObjectMapper mapper = new ObjectMapper();
            Map<String, String> requestData = mapper.readValue(requestBody, Map.class);

            // Get parameters
            String username = requestData.get("username");
            String password = requestData.get("password");
            String captcha = requestData.get("captcha");

            // Get session id
            String sessionId = exchange.getRequestHeaders().getFirst("Cookie");
            if (sessionId == null) {
                sendResponse(exchange, 400, "{\"code\": 400, \"message\": \"Session not found\"}");
                return;
            }
            sessionId = sessionId.split("=")[1];

            // Verify captcha
            String storedCaptcha = captchaCache.get(sessionId);
            if (storedCaptcha == null || !storedCaptcha.equals(captcha)) {
                sendResponse(exchange, 400, "{\"code\": 400, \"message\": \"Captcha error\"}");
                return;
            }

            // Verify username and password
            if (!"admin".equals(username) || !"admin123".equals(password)) {
                sendResponse(exchange, 400, "{\"code\": 400, \"message\": \"Username or password error\"}");
                return;
            }

            // Generate JWT token
            String token = generateToken(username);

            // Clear captcha
            captchaCache.remove(sessionId);

            // Build response
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("code", 200);
            responseData.put("message", "Login success");
            Map<String, Object> data = new HashMap<>();
            data.put("token", token);
            Map<String, String> user = new HashMap<>();
            user.put("username", username);
            data.put("user", user);
            responseData.put("data", data);

            sendResponse(exchange, 200, mapper.writeValueAsString(responseData));
        }
    }

    // Generate random string
    private static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(length);
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    // Generate JWT token
    private static String generateToken(String username) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", username);
        claims.put("role", "admin");
        
        return Jwts.builder()
                .setSubject(username)
                .setClaims(claims)
                .setExpiration(new java.util.Date(System.currentTimeMillis() + TOKEN_EXPIRY))
                .signWith(SECRET_KEY)
                .compact();
    }

    // Send response
    private static void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(statusCode, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.flush();
        os.close();
    }
}
