package io.github.paulpope.temulang.auth.services;

import io.github.paulpope.temulang.auth.dto.LoginRequest;
import io.github.paulpope.temulang.auth.dto.LoginResponse;
import io.github.paulpope.temulang.auth.dto.RegisterRequest;
import io.github.paulpope.temulang.auth.dto.VerifyRequest;
import io.github.paulpope.temulang.auth.entities.UnverifiedUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

//TODO: Проброс некоторых ошибок дальше и обработка некоторых ошибок тут.
//TODO: Создать кастомные ошибки.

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

    public void signUp(RegisterRequest request) {

        var unverifiedUser = UnverifiedUser
                .builder()
                .setEmail(request.getEmail())
                .setPasswordHash(passwordEncoder.encode(request.getPassword()))
                .setCreatedAt(LocalDateTime.now())
                .setVerificationCode(generateVerificationCode())
                .build();

        usersService.createUnverifiedUser(unverifiedUser);
    }

    public void verifyAccount(VerifyRequest request) throws Exception {
        var unverifiedUser = usersService.getUnverifiedUserByEmail(request.getEmail());

        if (!unverifiedUser.getVerificationCode().equals(request.getVerifyCode())) {
            throw new Exception("Invalid credentials");
        }

        usersService.verifyUser(unverifiedUser);
    }

    public void sendVerificationCode(String email) throws Exception {
        var unverifiedUser = usersService.getUnverifiedUserByEmail(email);

            if (unverifiedUser.getCreatedAt().isBefore(LocalDateTime.now().minusMinutes(60))) {
                String newCode = generateVerificationCode();
                unverifiedUser.setVerificationCode(newCode);
                unverifiedUser.setCreatedAt(LocalDateTime.now());
                usersService.updateUnverifiedUser(unverifiedUser);
            }
            mailService.sendVerificationMail(unverifiedUser.getEmail(), unverifiedUser.getVerificationCode());
    }

    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
        ));

        var user = usersService.userDetailsService().loadUserByUsername(request.getEmail());

        var jwt = jwtService.generateToken(user);
        return new LoginResponse(jwt);
    }

    private String generateVerificationCode() {
        int code = 1000 + new Random().nextInt(9000);
        return String.valueOf(code);
    }
}
