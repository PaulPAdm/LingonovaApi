package io.github.paulpope.lingonova.auth.usecases.handlers;

import io.github.paulpope.lingonova.auth.dto.UserDetails;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.exceptions.UserNotFoundException;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import io.github.paulpope.lingonova.auth.usecases.commands.GetUserByIdQuery;
import io.github.paulpope.lingonova.core.usecases.commands.Query;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetUserByIdHandler implements Query<GetUserByIdQuery, UserDetails> {
    private final UsersRepository usersRepository;
    //TODO Mapper

    @Override
    public UserDetails handle(GetUserByIdQuery input) {
        User user = usersRepository.findById(input.id()).orElseThrow(UserNotFoundException::new);
        return new UserDetails(user.getId(), user.getEmail());
    }
}
