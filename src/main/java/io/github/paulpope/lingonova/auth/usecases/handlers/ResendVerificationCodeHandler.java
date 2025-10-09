package io.github.paulpope.lingonova.auth.usecases.handlers;

import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.entities.Verification;
import io.github.paulpope.lingonova.auth.exceptions.UserNotFoundException;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import io.github.paulpope.lingonova.auth.components.CodeHasher;
import io.github.paulpope.lingonova.auth.usecases.commands.ResendVerificationCodeCommand;
import io.github.paulpope.lingonova.core.MailService;
import io.github.paulpope.lingonova.core.usecases.commands.Command;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ResendVerificationCodeHandler implements Command<ResendVerificationCodeCommand, Void> {
    private final MailService mailService;
    private final UsersRepository usersRepository;
    private final CodeHasher codeHasher;

    @Override
    public Void handle(ResendVerificationCodeCommand input) {
        User user = usersRepository.findByEmail(input.email()).orElseThrow(UserNotFoundException::new);

        user.getVerification().ensureCanResend(Instant.now(), Duration.ofSeconds(60));
        val newVerifyCode = String.valueOf(Verification.generateRandomCode());
        user.getVerification().issueNewCode(newVerifyCode, Instant.now(), codeHasher);

        mailService.sendVerificationMail(input.email(), newVerifyCode);
        return null;
    }
}
