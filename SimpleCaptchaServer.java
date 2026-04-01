import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.awt.image.BufferedImage;
import java.awt.*;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public class SimpleCaptchaServer {
    
    // Memory cache for storing captcha information
    private static final ConcurrentHashMap<String, String> captchaCache = new ConcurrentHashMap<>();
    
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(8081);
            System.out.println("Captcha server started successfully, listening on port 8081");
            
            while (true) {
                Socket socket = serverSocket.accept();
                new Thread(() -> handleRequest(socket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private static void handleRequest(Socket socket) {
        try {
            // Read request
            byte[] buffer = new byte[1024];
            int read = socket.getInputStream().read(buffer);
            String request = new String(buffer, 0, read);
            
            // Parse request path
            String[] lines = request.split("\r\n");
            String[] firstLine = lines[0].split(" ");
            String path = firstLine[1];
            
            // Handle captcha request
            if (path.startsWith("/api/auth/captcha")) {
                handleCaptchaRequest(socket, path);
            } else if (path.startsWith("/api/auth/login")) {
                handleLoginRequest(socket, request);
            } else {
                send404Response(socket);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    private static void handleCaptchaRequest(Socket socket, String path) throws IOException {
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
        
        // Store captcha to cache (using simple session ID, should get from Cookie or header in real scenario)
        String sessionId = "test-session-" + System.currentTimeMillis();
        captchaCache.put(sessionId, captcha);
        System.out.println("Generated captcha: " + captcha + " Session ID: " + sessionId);
        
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
        
        // Send response
        OutputStream os = socket.getOutputStream();
        os.write("HTTP/1.1 200 OK\r\n".getBytes());
        os.write("Content-Type: image/jpeg\r\n".getBytes());
        os.write("Cache-Control: no-cache\r\n".getBytes());
        os.write("Pragma: no-cache\r\n".getBytes());
        os.write("Expires: 0\r\n".getBytes());
        os.write(("Set-Cookie: JSESSIONID=" + sessionId + "; Path=/; HttpOnly\r\n").getBytes());
        os.write("\r\n".getBytes());
        
        // Output image
        javax.imageio.ImageIO.write(image, "jpeg", os);
        os.flush();
    }
    
    private static void handleLoginRequest(Socket socket, String request) throws IOException {
        // Simple login handling, should parse JSON request body in real scenario
        OutputStream os = socket.getOutputStream();
        os.write("HTTP/1.1 200 OK\r\n".getBytes());
        os.write("Content-Type: application/json\r\n".getBytes());
        os.write("\r\n".getBytes());
        os.write("{\"code\": 200, \"message\": \"Login successful\", \"data\": {\"token\": \"test-token\", \"user\": {\"username\": \"admin\"}}}".getBytes());
        os.flush();
    }
    
    private static void send404Response(Socket socket) throws IOException {
        OutputStream os = socket.getOutputStream();
        os.write("HTTP/1.1 404 Not Found\r\n".getBytes());
        os.write("Content-Type: text/plain\r\n".getBytes());
        os.write("\r\n".getBytes());
        os.write("404 Not Found".getBytes());
        os.flush();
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
}