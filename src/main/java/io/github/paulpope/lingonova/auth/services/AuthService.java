package io.github.paulpope.lingonova.auth.services;

import io.github.paulpope.lingonova.auth.Role;
import io.github.paulpope.lingonova.auth.dto.requests.*;
import io.github.paulpope.lingonova.auth.dto.responses.*;
import io.github.paulpope.lingonova.auth.entities.UnverifiedUser;
import io.github.paulpope.lingonova.auth.exceptions.EmailVerificationCodeInvalidException;
import io.github.paulpope.lingonova.auth.exceptions.RegistrationConflictException;
import io.micrometer.common.lang.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UsersService usersService;
    private final JwtService jwtService;
    private final MailService mailService;

    @Autowired
    public AuthService(MailService mailService,
                       UsersService usersService,
                       AuthenticationManager authenticationManager,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.mailService = mailService;
        this.usersService = usersService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public RegisterResponse register(@NonNull RegisterRequest request) {
        if (usersService.isUserVerified(request.email())) {
            throw new RegistrationConflictException("Email already in use");
        }

        var unverifiedUser = UnverifiedUser
                .builder()
                .email(request.email())
                .passwordHash(passwordEncoder.encode(request.password()))
                .createdAt(LocalDateTime.now())
                .verificationCode(generateVerificationCode())
                .build();

        if (usersService.isUserInVerifyingProcess(request.email())) {
            usersService.updateUnverifiedUser(unverifiedUser);
        } else {
            usersService.createUnverifiedUser(unverifiedUser);
        }

        sendVerificationCode(request.email());
        return new RegisterResponse("User registered successfully");
    }

    public VerifyResponse verifyAccount(VerifyRequest request) {
        UnverifiedUser unverifiedUser = usersService.getUnverifiedUserByEmail(request.email());

        if (!unverifiedUser.getVerificationCode().equals(request.verifyCode())) {
            throw new EmailVerificationCodeInvalidException("Invalid code");
        }

        verifyUser(unverifiedUser);
        return new VerifyResponse("User verified successfully");
    }

    public SendVerifyMailResponse sendVerificationCode(String email) {
        var unverifiedUser = usersService.getUnverifiedUserByEmail(email);

        if (unverifiedUser.getCreatedAt().isBefore(LocalDateTime.now().minusMinutes(60))) {
            String newCode = generateVerificationCode();
            unverifiedUser.setVerificationCode(newCode);
            unverifiedUser.setCreatedAt(LocalDateTime.now());
            usersService.updateUnverifiedUser(unverifiedUser);
        }
        mailService.sendVerificationMail(unverifiedUser.getEmail(), unverifiedUser.getVerificationCode());
        return new SendVerifyMailResponse(email, "Code send successfully");
    }

    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        var user = usersService.userDetailsService().loadUserByUsername(request.email());
        var role = switch (request.appType()) {
            case USER_APP -> Role.USER;
            case CREATOR_APP -> Role.CREATOR;
            case ADMIN_APP -> Role.ADMIN;
        };

        var jwt = jwtService.generateToken(user, role);
        return new LoginResponse(jwt);
    }

    private void verifyUser(UnverifiedUser unverifiedUser) {
        usersService.createVerifiedUser(unverifiedUser);
        usersService.deleteUnverifiedUser(unverifiedUser);
    }

    private String generateVerificationCode() {
        int code = 1000 + new Random().nextInt(9000);
        return String.valueOf(code);
    }
}
