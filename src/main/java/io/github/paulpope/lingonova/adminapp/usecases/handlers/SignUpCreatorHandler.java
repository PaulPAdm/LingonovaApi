package io.github.paulpope.lingonova.adminapp.usecases.handlers;

import io.github.paulpope.lingonova.adminapp.usecases.commands.SignUpCreatorCommand;

import io.github.paulpope.lingonova.auth.dto.UserSummary;
import io.github.paulpope.lingonova.auth.dto.mappers.UserSummaryMapper;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.exceptions.UserAlreadyExistException;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import io.github.paulpope.lingonova.core.usecases.commands.Command;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SignUpCreatorHandler implements Command<SignUpCreatorCommand, UserSummary> {
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserSummaryMapper mapper;

    @Override
    public UserSummary handle(SignUpCreatorCommand input) {
        if (usersRepository.existsByEmail(input.email())){
            throw new UserAlreadyExistException();
        }

        val newUser = User.createCreator(input.email(), passwordEncoder.encode(input.password()));

        return mapper.toSummary(usersRepository.save(newUser));
    }
}
