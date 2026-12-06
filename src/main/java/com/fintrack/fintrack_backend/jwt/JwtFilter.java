package com.fintrack.fintrack_backend.jwt;

import com.fintrack.fintrack_backend.service.CustomUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

        @Autowired
        private JwtUtil jwtUtil;

        @Autowired
        private CustomUserDetailsService customUserDetailsService;

        // Skip JWT filtering for CORS preflight requests
        @Override
        protected boolean shouldNotFilter(HttpServletRequest request) {
                return "OPTIONS".equalsIgnoreCase(request.getMethod());
        }

        @Override
        protected void doFilterInternal(
                        HttpServletRequest request,
                        HttpServletResponse response,
                        FilterChain filterChain) throws ServletException, IOException {

                System.out.println("=== JWT FILTER RUNNING ===");

                String authHeader = request.getHeader("Authorization");

                System.out.println("HEADER = " + authHeader);

                if (authHeader != null && authHeader.startsWith("Bearer ")) {

                        String token = authHeader.substring(7);

                        System.out.println("TOKEN = " + token);

                        if (jwtUtil.validateToken(token)) {

                                String email = jwtUtil.extractEmail(token);

                                System.out.println("EMAIL = " + email);

                                UserDetails userDetails = customUserDetailsService.loadUserByUsername(email);

                                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                                                userDetails,
                                                null,
                                                userDetails.getAuthorities());

                                SecurityContextHolder
                                                .getContext()
                                                .setAuthentication(auth);

                                System.out.println("AUTHENTICATION SET");

                        } else {
                                System.out.println("TOKEN INVALID");
                        }
                }

                filterChain.doFilter(request, response);
        }
}
