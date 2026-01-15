package com.ordermanagement.orderManagementApp.util;

import com.ordermanagement.orderManagementApp.JwtService;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class AuthHelper {

    private final JwtService jwtService;

    public AuthHelper(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    public Long getCurrentUserId() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
                .getRequest();

        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("No JWT token found in request");
        }
        String token = authHeader.substring(7);
        return jwtService.extractUserId(token);
    }
}

