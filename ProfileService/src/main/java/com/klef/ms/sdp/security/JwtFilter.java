
package com.klef.ms.sdp.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.klef.ms.sdp.service.ProfileService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private ProfileService service;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain)
            throws ServletException, IOException {

        // Get request URI
        String requestURI = request.getRequestURI();
        String path = request.getRequestURI();

        System.out.println();
        System.out.println("======================================");
        System.out.println("PROFILE SERVICE JWT FILTER");
        System.out.println("Request URI: " + requestURI);
        System.out.println("Servlet Path: " + path);
        System.out.println("======================================");

     // PUBLIC ENDPOINTS
      

     // PUBLIC ENDPOINTS
        boolean isPublicEndpoint =
                path.equals("/profile")
                || path.equals("/profile/")
                || path.equals("/profile/test")
                || path.equals("/profile/test/")
                || path.equals("/profile/login")
                || path.equals("/profile/add")
                || path.startsWith("/swagger-ui")
                || path.startsWith("/v3/api-docs")
                || path.startsWith("/actuator");

        // SKIP JWT VALIDATION FOR PUBLIC ENDPOINTS
        if (isPublicEndpoint) {
            System.out.println("Public Endpoint - JWT validation skipped");
            chain.doFilter(request, response);
            return;
        }

        System.out.println(
                "Protected Endpoint - JWT validation required");

        // Read Authorization header
        String header = request.getHeader("Authorization");

        System.out.println("Authorization Header = " + header);

        // Check Bearer token
        if (header == null || !header.startsWith("Bearer ")) {
            sendErrorResponse(
                    response,
                    401,
                    "Authorization header is missing or invalid");
            return;
        }

        // Extract token
        String token = header.substring(7).trim();

        if (token.isEmpty()) {
            sendErrorResponse(
                    response,
                    401,
                    "Authorization token is empty");
            return;
        }

        try {
            // Extract username/email from JWT
            String username = jwtUtil.extractUsername(token);

            System.out.println("Username from JWT = " + username);

            // Check existing authentication
            if (SecurityContextHolder.getContext()
                    .getAuthentication() == null) {

                // Load profile from database
                UserDetails userDetails =
                        service.loadUserByUsername(username);

                // Validate JWT
                if (userDetails != null
                        && jwtUtil.validateToken(token, userDetails)) {

                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities());

                    // Add request details
                    authToken.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request));

                    // Store authentication
                    SecurityContextHolder.getContext()
                            .setAuthentication(authToken);

                    System.out.println("JWT validation successful");
                    System.out.println(
                            "User Authorities = "
                                    + userDetails.getAuthorities());

                } else {
                    sendErrorResponse(
                            response,
                            401,
                            "Invalid or expired token");
                    return;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();

            sendErrorResponse(
                    response,
                    401,
                    "Invalid token");
            return;
        }

        // Continue request
        chain.doFilter(request, response);
    }

    // Send JSON error response
    private void sendErrorResponse(
            HttpServletResponse response,
            int status,
            String message)
            throws IOException {

        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String jsonResponse =
                "{\"error\":\"Unauthorized\",\"message\":\""
                        + message
                        + "\"}";

        response.getWriter().write(jsonResponse);
    }
}
