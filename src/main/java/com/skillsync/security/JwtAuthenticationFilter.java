package com.skillsync.security;

import com.skillsync.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        // Read Authorization Header
        final String authHeader = request.getHeader("Authorization");

        // Debug
        System.out.println("====================================");
        System.out.println("Incoming Request : " + request.getRequestURI());
        System.out.println("Authorization : " + authHeader);

        // If token not present
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("No Bearer Token Found");
            System.out.println("====================================");

            filterChain.doFilter(request, response);
            return;
        }

        // Extract Token
        String jwt = authHeader.substring(7);

        String email = null;

        try {
            email = jwtUtil.extractUsername(jwt);
            System.out.println("Email Extracted : " + email);

        } catch (Exception e) {

            System.out.println("JWT Parsing Failed");
            e.printStackTrace();

            filterChain.doFilter(request, response);
            return;
        }

        // Authenticate User
        if (email != null &&
                SecurityContextHolder.getContext().getAuthentication() == null) {

            UserDetails userDetails =
                    customUserDetailsService.loadUserByUsername(email);

            System.out.println("Loaded User : " + userDetails.getUsername());
            System.out.println("Authorities : " + userDetails.getAuthorities());

            if (jwtUtil.validateToken(jwt, userDetails.getUsername())) {

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities());

                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request));

                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);

                System.out.println("JWT Authentication SUCCESS");
            } else {

                System.out.println("JWT Validation FAILED");
            }
        }

        System.out.println("====================================");

        filterChain.doFilter(request, response);
    }
}