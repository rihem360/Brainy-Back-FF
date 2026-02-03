package com.Backend.Net4Molly.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
private final JwtService jwtService;
private final UserDetailsService userDetailsService;
@Autowired
    public JwtAuthenticationFilter(JwtService jwtService, UserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }
    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,@NonNull FilterChain filterChain) throws ServletException, IOException {

            final String authHeader = request.getHeader("Authorization");
            final String jwt;
            final String email;
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                if(request.getServerPort() == 8081)
                {
                    System.out.println("port Number"+request.getServerPort());
                    System.out.println("url = "+request.getRequestURI().toString());
                    filterChain.doFilter(request, response);
                    return;
                }
                if (request.getRequestURI().toString().startsWith("/api/v1/auth") || request.getRequestURI().toString().startsWith("/api/image")
                        || request.getRequestURI().toString().startsWith("/admin")

                ) {
                    System.out.println("port Number"+request.getServerPort());
                    filterChain.doFilter(request, response);
                    return;
                }
            }
            System.out.println("authHeader = " + request.getHeader("Authorization"));
             System.out.println("url = "+request.getRequestURI().toString());
            jwt = authHeader.substring(7);
            System.out.println("tokens = " + jwt);
            email = jwtService.extractUsername(jwt);
            System.out.println("email = " + email);
            if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = this.userDetailsService.loadUserByUsername(email);
                if (jwtService.isTokenValid(jwt, userDetails)) {
                    UsernamePasswordAuthenticationToken authenticationToken
                            = new UsernamePasswordAuthenticationToken(userDetails,
                            null,
                            userDetails.getAuthorities());
                    authenticationToken.setDetails(
                            new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
                filterChain.doFilter(request, response);
            }
    }
    }

