package io.github.paulpope.lingonova.auth.usecases.handlers;

import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.entities.Verification;
import io.github.paulpope.lingonova.auth.exceptions.UserAlreadyExistException;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import io.github.paulpope.lingonova.auth.components.CodeHasher;
import io.github.paulpope.lingonova.auth.usecases.commands.SignUpUserCommand;
import io.github.paulpope.lingonova.core.MailService;
import io.github.paulpope.lingonova.core.usecases.commands.Command;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@RequiredArgsConstructor
@Service
public class SignUpUserHandler implements Command<SignUpUserCommand, Long> {
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final CodeHasher codeHasher;
    private final MailService mailService;
    
    @Override
    public Long handle(SignUpUserCommand input) {
        if (usersRepository.existsByEmail(input.email())) {
            throw new UserAlreadyExistException();
        }
        String hashedPassword = passwordEncoder.encode(input.password());
        User newUser = User.createUser(input.email(), hashedPassword);
        Long userId = usersRepository.save(newUser).getId();

        val verifyCode = String.valueOf(Verification.generateRandomCode()) ;
        newUser.getVerification().issueNewCode(verifyCode, Instant.now(), codeHasher);
        mailService.sendVerificationMail(newUser.getEmail(), verifyCode);

        return userId;
    }
}
