package io.github.paulpope.temulang.services;

import io.github.paulpope.temulang.dto.LoginRequest;
import io.github.paulpope.temulang.dto.RegisterRequest;
import io.github.paulpope.temulang.dto.VerifyRequest;
import io.github.paulpope.temulang.entities.UnverifiedUser;
import io.github.paulpope.temulang.entities.User;
import io.github.paulpope.temulang.repositories.UnverifiedUsersRepository;
import io.github.paulpope.temulang.repositories.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthService {
    private final UnverifiedUsersRepository unverifiedUsersRepository;
    private final UsersRepository usersRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final MailSenderService mailSender;

    @Autowired
    public AuthService(UsersRepository usersRepository, MailSenderService mailSender, UnverifiedUsersRepository unverifiedUsersRepository) {
        this.usersRepository = usersRepository;
        this.mailSender = mailSender;
        this.unverifiedUsersRepository = unverifiedUsersRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.jwtService = new JwtService();
    }

    public void register(RegisterRequest request) throws Exception {
        if (usersRepository.findByEmail(request.getEmail()).isPresent()){
            throw new Exception("Email already registered");
        }

        var unverifiedUser = new UnverifiedUser();
        unverifiedUser.setEmail(request.getEmail());
        unverifiedUser.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        unverifiedUser.setVerificationCode(generateVerificationCode());
        unverifiedUser.setCreatedAt(LocalDateTime.now());
        unverifiedUsersRepository.save(unverifiedUser);
        sendVerificationCode(request.getEmail());
    }

    public void verifyAccount(VerifyRequest request) throws Exception {
        Optional<UnverifiedUser> optional = unverifiedUsersRepository.findByEmail(request.getEmail());

        if (optional.isEmpty()) {
            throw new Exception("Invalid credentials");
        }

        UnverifiedUser unverifiedUser = optional.get();
        if (!unverifiedUser.getVerificationCode().equals(request.getVerifyCode())) {
            throw new Exception("Invalid credentials");
        }

        User user = new User();
        user.setEmail(unverifiedUser.getEmail());
        user.setPasswordHash(unverifiedUser.getPasswordHash());
        usersRepository.save(user);
        unverifiedUsersRepository.delete(unverifiedUser);
    }

    public void sendVerificationCode(String email) throws Exception {
        unverifiedUsersRepository.findByEmail(email).ifPresent(unverifiedUser -> {
            if (unverifiedUser.getCreatedAt().isBefore(LocalDateTime.now().minusMinutes(5))) {
                String newCode = generateVerificationCode();
                unverifiedUser.setVerificationCode(newCode);
                unverifiedUser.setCreatedAt(LocalDateTime.now());
                unverifiedUsersRepository.save(unverifiedUser);
            }

            mailSender.sendVerificationMail(unverifiedUser.getEmail(), unverifiedUser.getVerificationCode());
        });
    }

    public String login(LoginRequest request) throws Exception {
        var userOpt = usersRepository.findByEmail(request.getEmail());

        if (userOpt.isEmpty()){
            throw new Exception("Invalid credentials");
        }

        var user = userOpt.get();

        if(!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())){
            throw new Exception("Invalid credentials");
        }
        return jwtService.generateToken(user.getEmail());
    }

    private String generateVerificationCode() {
        int code = 1000 + new Random().nextInt(9000); // 1000–9999
        return String.valueOf(code);
    }
}
