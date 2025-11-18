package com.Bankapp.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.filter.OncePerRequestFilter;
import com.Bankapp.repository.UserRepository;

import java.io.IOException;
import java.util.List;

public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepo;

    public JwtAuthFilter(JwtUtil jwtUtil, UserRepository userRepo) {
        this.jwtUtil = jwtUtil;
        this.userRepo = userRepo;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        String header = req.getHeader("Authorization");

        // Only proceed if Bearer token is present
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);

            try {
                if (jwtUtil.validateToken(token)) {
                    String email = jwtUtil.extractUsername(token);

                    // Proceed only if no auth is already set
                    if (SecurityContextHolder.getContext().getAuthentication() == null) {
                        userRepo.findByEmail(email).ifPresent(user -> {
                            var auth = new UsernamePasswordAuthenticationToken(
                                    user.getEmail(),
                                    null,
                                    List.of(new SimpleGrantedAuthority(user.getRole()))
                            );
                            SecurityContextHolder.getContext().setAuthentication(auth);
                        });
                    }
                }
            } catch (Exception ex) {
                System.err.println("JWT validation failed: " + ex.getMessage());
                // Optionally send a 401 response
                // res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                // return;
            }
        }

        chain.doFilter(req, res);
    }
}
