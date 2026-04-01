package com.neutech.his.controller;

import com.neutech.his.common.Result;
import com.neutech.his.entity.User;
import com.neutech.his.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/captcha")
    public void getCaptcha(HttpServletRequest request, HttpServletResponse response) throws IOException {
        authService.generateCaptcha(request, response);
    }

    @PostMapping("/login")
    public Result login(@RequestBody User user, HttpServletRequest request) {
        return authService.login(user, request);
    }

    @PostMapping("/logout")
    public Result logout(HttpServletRequest request) {
        return authService.logout(request);
    }

    @PostMapping("/refresh")
    public Result refreshToken(HttpServletRequest request) {
        return authService.refreshToken(request);
    }
}
