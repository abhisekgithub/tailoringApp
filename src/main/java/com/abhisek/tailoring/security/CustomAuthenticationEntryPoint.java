package com.abhisek.tailoring.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;

public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        String json = """
        {
          "status": 401,
          "error": "Unauthorized",
          "message": "Authentication required to access this resource",
          "path": "%s"
        }
        """.formatted(request.getRequestURI());

        response.getWriter().write(json);
    }
}
