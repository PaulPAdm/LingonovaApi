package io.github.paulpope.lingonova.auth.providers;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.exceptions.LoginException;
import io.github.paulpope.lingonova.auth.services.JwtService;
import io.github.paulpope.lingonova.auth.services.UsersService;
import io.github.paulpope.lingonova.auth.tokens.JwtPreAuthenticationToken;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JwtAuthenticationProvider implements AuthenticationProvider {
    private final JwtService jwtService;
    private final UsersService usersService;

    @Autowired
    public JwtAuthenticationProvider(JwtService jwtService, UsersService usersService) {
        this.jwtService = jwtService;
        this.usersService = usersService;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String token = authentication.getCredentials().toString();

        Claims claims = jwtService.verifyAndExtractClaims(token);

        var email = claims.getSubject();
        User userFromDb = usersService.getUserByEmail(email);

        if (userFromDb == null) {
            throw new LoginException("Invalid email");
        }

        if(!userFromDb.getVerification().isVerified()){
            throw new LoginException("User is not verified");
        }

        String roleFromToken = claims.get("role", String.class);
        Role tokenRole = Role.valueOf(roleFromToken);

        if (userFromDb.getRole().compareTo(tokenRole) < 0) {
            throw new LoginException("Invalid role");
        }

        return new UsernamePasswordAuthenticationToken(
                userFromDb,
                null,
                List.of(new SimpleGrantedAuthority("ROLE_" + tokenRole.name()))
        );
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return JwtPreAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
