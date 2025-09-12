package io.github.paulpope.lingonova.auth.components;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.exceptions.InvalidTokenException;
import io.github.paulpope.lingonova.auth.services.JwtService;
import io.github.paulpope.lingonova.auth.services.UsersService;
import io.micrometer.common.lang.NonNull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {
    public static final String BEARER_PREFIX = "Bearer ";
    public static final String HEADER_NAME = "Authorization";

    private final JwtService jwtService;
    private final UsersService usersService;

    @Autowired
    public JwtFilter(JwtService jwtService, UsersService usersService) {
        this.jwtService = jwtService;
        this.usersService = usersService;
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        if (SecurityContextHolder.getContext().getAuthentication() != null) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader(HEADER_NAME);
        if (StringUtils.isBlank(authHeader) || !authHeader.startsWith(BEARER_PREFIX)) {
            throw new InvalidTokenException("Missing or invalid Authorization header");
        }

        String jwt = authHeader.substring(BEARER_PREFIX.length());

        String userEmail = jwtService.extractUserEmail(jwt);
        if (StringUtils.isBlank(userEmail)) {
            throw new InvalidTokenException("Invalid token: missing subject/email");
        }

        Role role = jwtService.extractRole(jwt);

        UserDetails userDetails;
        Role userRoleDb;
        try {
            userDetails = usersService.userDetailsService().loadUserByUsername(userEmail);
            userRoleDb = ((User)userDetails).getRole();
        } catch (UsernameNotFoundException ex) {
            throw new InvalidTokenException("User not found for token subject: " + userEmail);
        }

        if (!jwtService.isTokenValid(jwt, userDetails)) {
            throw new InvalidTokenException("Invalid token");
        }

        if (!(role.compareTo(userRoleDb) <= 0)){
            throw new InvalidTokenException("Invalid role");
        }

        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authToken);
        SecurityContextHolder.setContext(context);

        filterChain.doFilter(request, response);
    }
}