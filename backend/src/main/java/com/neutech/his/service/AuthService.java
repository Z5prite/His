package com.neutech.his.service;

import com.neutech.his.common.Result;
import com.neutech.his.entity.User;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface AuthService {

    void generateCaptcha(HttpServletRequest request, HttpServletResponse response) throws IOException;

    Result login(User user, HttpServletRequest request);

    Result logout(HttpServletRequest request);

    Result refreshToken(HttpServletRequest request);
}
