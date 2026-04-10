package com.neutech.his.interceptor;

import com.neutech.his.common.Result;
import com.neutech.his.config.JwtConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }

        String token = request.getHeader("Authorization");

        if (token == null || !token.startsWith("Bearer ")) {
            sendUnauthorized(response, "缺少token或token格式错误");
            return false;
        }

        token = token.substring(7);

        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(JwtConfig.getSecretKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            request.setAttribute("user", claims.getSubject());
            request.setAttribute("username", claims.get("username"));
            return true;
        } catch (Exception e) {
            sendUnauthorized(response, "token无效或已过期");
            return false;
        }
    }

    private void sendUnauthorized(HttpServletResponse response, String message) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        Result result = Result.error(message);
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = new com.fasterxml.jackson.databind.ObjectMapper();
        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}