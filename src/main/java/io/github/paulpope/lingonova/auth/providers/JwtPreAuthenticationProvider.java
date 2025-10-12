package io.github.paulpope.lingonova.auth.providers;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import io.github.paulpope.lingonova.auth.services.JwtService;
import io.github.paulpope.lingonova.auth.providers.tokens.JwtPreAuthenticationToken;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtPreAuthenticationProvider implements AuthenticationProvider {
    private final JwtService jwtService;
    private final UsersRepository usersRepository;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String token = authentication.getCredentials().toString();

        Claims claims = jwtService.verifyAndExtractClaims(token);
        var email = claims.getSubject();

        User userFromDb = usersRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("user not found"));

        if(!userFromDb.getVerification().isVerified()){
            throw new DisabledException("user is not verified");
        }

        String roleFromToken = claims.get("role", String.class);
        Role tokenRole = Role.valueOf(roleFromToken);

        if (userFromDb.getRole().compareTo(tokenRole) < 0) {
            throw new InsufficientAuthenticationException("insufficient role");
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
