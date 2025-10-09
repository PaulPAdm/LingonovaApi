package io.github.paulpope.lingonova.auth.usecases.handlers;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.exceptions.UserVerifiedException;
import io.github.paulpope.lingonova.auth.services.JwtService;
import io.github.paulpope.lingonova.auth.usecases.commands.LoginCommand;
import io.github.paulpope.lingonova.core.usecases.commands.Command;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginHandler implements Command<LoginCommand, String> {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public String handle(LoginCommand input) {
        User user = authenticate(input.email(), input.passwordHash());

        if (!user.getVerification().isVerified()){
            throw new UserVerifiedException();
        }

        var role = switch (input.appType()) {
            case USER_APP -> Role.USER;
            case CREATOR_APP -> Role.CREATOR;
            case ADMIN_APP -> Role.ADMIN;
        };

        return jwtService.generateToken(user, role);
    }

    private User authenticate(String email, String password) {
        final Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        return  (User) auth.getPrincipal();
    }
}
