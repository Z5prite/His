package com.neutech.his.service.impl;

import com.neutech.his.common.Result;
import com.neutech.his.entity.User;
import com.neutech.his.service.AuthService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;
import java.security.Key;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthServiceImpl implements AuthService {

    // 用于存储验证码信息的内存缓存，当Redis不可用时使用
    private static final Map<String, String> captchaCache = new ConcurrentHashMap<>();
    
    // JWT密钥
    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    
    // 验证码有效期（毫秒）
    private static final long CAPTCHA_EXPIRY = 15 * 60 * 1000;
    
    // JWT token有效期（毫秒）
    private static final long TOKEN_EXPIRY = 24 * 60 * 60 * 1000;

    @Override
    public void generateCaptcha(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 设置响应类型
        response.setContentType("image/jpeg");
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);

        // 生成验证码
        int width = 120;
        int height = 40;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // 设置背景色
        g.setColor(new Color(240, 240, 240));
        g.fillRect(0, 0, width, height);

        // 生成随机验证码
        String captcha = generateRandomString(4);
        
        // 存储验证码到缓存
        String sessionId = request.getSession().getId();
        captchaCache.put(sessionId, captcha);
        
        // 设置字体
        g.setFont(new Font("Arial", Font.BOLD, 20));

        // 生成随机颜色
        Random random = new Random();
        for (int i = 0; i < captcha.length(); i++) {
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            g.drawString(String.valueOf(captcha.charAt(i)), 20 + i * 25, 25);
        }

        // 添加干扰线
        for (int i = 0; i < 5; i++) {
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            g.drawLine(random.nextInt(width), random.nextInt(height), random.nextInt(width), random.nextInt(height));
        }

        // 添加噪点
        for (int i = 0; i < 30; i++) {
            g.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
            g.fillOval(random.nextInt(width), random.nextInt(height), 2, 2);
        }

        g.dispose();

        // 输出图像
        OutputStream os = response.getOutputStream();
        javax.imageio.ImageIO.write(image, "jpeg", os);
        os.flush();
        os.close();
    }

    @Override
    public Result login(User user, HttpServletRequest request) {
        // 验证验证码
        String sessionId = request.getSession().getId();
        String storedCaptcha = captchaCache.get(sessionId);
        
        if (storedCaptcha == null || !storedCaptcha.equals(user.getCaptcha())) {
            return Result.error("验证码错误");
        }
        
        // 验证用户名和密码（这里简化处理，实际应该从数据库查询）
        if (!"admin".equals(user.getUsername()) || !"admin123".equals(user.getPassword())) {
            return Result.error("用户名或密码错误");
        }
        
        // 生成JWT token
        String token = generateToken(user);
        
        // 清除验证码
        captchaCache.remove(sessionId);
        
        // 构建返回结果
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        
        return Result.success(data);
    }

    @Override
    public Result logout(HttpServletRequest request) {
        // 清除session中的用户信息
        HttpSession session = request.getSession();
        session.invalidate();
        
        return Result.success("登出成功");
    }

    @Override
    public Result refreshToken(HttpServletRequest request) {
        // 从请求头获取token
        String token = request.getHeader("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            return Result.error("token无效");
        }
        
        token = token.substring(7);
        
        // 验证token并刷新
        try {
            // 解析token
            io.jsonwebtoken.Claims claims = Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            
            // 提取用户信息
            String username = claims.getSubject();
            
            // 生成新token
            User user = new User();
            user.setUsername(username);
            String newToken = generateToken(user);
            
            Map<String, Object> data = new HashMap<>();
            data.put("token", newToken);
            
            return Result.success(data);
        } catch (Exception e) {
            return Result.error("token无效");
        }
    }

    // 生成随机字符串
    private String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(length);
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    // 生成JWT token
    private String generateToken(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", user.getUsername());
        claims.put("role", "admin"); // 简化处理，实际应该从数据库查询角色
        
        return Jwts.builder()
                .setSubject(user.getUsername())
                .setClaims(claims)
                .setExpiration(new java.util.Date(System.currentTimeMillis() + TOKEN_EXPIRY))
                .signWith(SECRET_KEY)
                .compact();
    }
}
