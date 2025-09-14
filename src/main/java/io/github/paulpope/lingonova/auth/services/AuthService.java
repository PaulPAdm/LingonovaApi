package io.github.paulpope.lingonova.auth.services;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.dto.requests.*;
import io.github.paulpope.lingonova.auth.dto.responses.*;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.exceptions.RegistrationException;
import io.github.paulpope.lingonova.core.services.MailService;
import io.micrometer.common.lang.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsersService usersService;
    private final JwtService jwtService;
    private final VerificationService verificationService;
    private final MailService mailService;

    @Autowired
    public AuthService(
            MailService mailService,
            UsersService usersService,
            JwtService jwtService,
            VerificationService verificationService
    ) {
        this.mailService = mailService;
        this.usersService = usersService;
        this.jwtService = jwtService;
        this.verificationService = verificationService;
    }

    public RegisterResponse signUp(@NonNull RegisterRequest request) {

        if (usersService.existsByEmail(request.email())) {
            if(usersService.getUserByEmail(request.email()).getVerification().isVerified()){
                throw new RegistrationException("Email already in use");
            }else {
                usersService.deleteUserByEmail(request.email());
            }
        }
        final User user = usersService.register(request.email(), request.password(), Role.USER);
        final String rawCode;
        if (user.getVerification() == null) {
            rawCode = verificationService.issue(user);
        } else {
            rawCode = verificationService.resend(user);
        }
        mailService.sendVerificationMail(user, rawCode);
        return new RegisterResponse("User registered successfully");
    }

    public VerifyResponse verify(VerifyRequest request) {
        final User user = usersService.getUserByEmail(request.email());
        verificationService.verify(user, request.verifyCode());

        return new VerifyResponse("User verified successfully");
    }

    public LoginResponse login(LoginRequest request) {
        final User user = usersService.authenticate(request.email(), request.password());

        var role = switch (request.appType()) {
            case USER_APP -> Role.USER;
            case CREATOR_APP -> Role.CREATOR;
            case ADMIN_APP -> Role.ADMIN;
        };

        var jwt = jwtService.generateToken(user, role);
        return new LoginResponse(jwt);
    }

    public SendVerifyMailResponse resendVerificationCode(String email) {
        final User user = usersService.getUserByEmail(email);
        String rawCode = verificationService.resend(user);
        mailService.sendVerificationMail(user, rawCode);
        return new SendVerifyMailResponse(user.getEmail(), "Verification code resend successfully");
    }
}
