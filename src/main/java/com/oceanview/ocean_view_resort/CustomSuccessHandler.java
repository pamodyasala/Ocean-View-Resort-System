package com.oceanview.ocean_view_resort;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.io.IOException;

public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException {

        if (authentication.getAuthorities().contains(
                new SimpleGrantedAuthority("ADMIN"))) {
            response.sendRedirect("/admin/dashboard");

        } else if (authentication.getAuthorities().contains(
                new SimpleGrantedAuthority("RECEPTIONIST"))) {
            response.sendRedirect("/receptionist/dashboard");

        } else if (authentication.getAuthorities().contains(
                new SimpleGrantedAuthority("MANAGER"))) {
            response.sendRedirect("/manager/dashboard");

        } else {
            response.sendRedirect("/login?error=true");
        }
    }
}