package io.github.paulpope.lingonova.auth.usecases.handlers;

import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.exceptions.UserNotFoundException;
import io.github.paulpope.lingonova.auth.exceptions.UserVerifiedException;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import io.github.paulpope.lingonova.auth.components.CodeHasher;
import io.github.paulpope.lingonova.auth.usecases.commands.VerifyUserCommand;
import io.github.paulpope.lingonova.core.MailService;
import io.github.paulpope.lingonova.core.usecases.commands.Command;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class VerifyUserHandler implements Command<VerifyUserCommand, Long> {
    private final UsersRepository usersRepository;
    private final CodeHasher codeHasher;
    private final MailService mailService;

    @Override
    public Long handle(VerifyUserCommand input) {
        User user = usersRepository.findByEmail(input.email()).orElseThrow(UserNotFoundException::new);

        if (user.getVerification().isVerified()){
            throw new UserVerifiedException();
        }
        user.getVerification().verify(input.code(), codeHasher);

        return user.getId();
    }
}
