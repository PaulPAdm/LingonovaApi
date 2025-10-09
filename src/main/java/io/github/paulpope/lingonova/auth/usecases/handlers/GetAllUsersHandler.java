package io.github.paulpope.lingonova.auth.usecases.handlers;


import io.github.paulpope.lingonova.auth.dto.UserSummary;
import io.github.paulpope.lingonova.auth.dto.mappers.UserSummaryMapper;
import io.github.paulpope.lingonova.auth.entities.User;
import io.github.paulpope.lingonova.auth.repositories.UsersRepository;
import io.github.paulpope.lingonova.auth.usecases.commands.GetAllUsersQuery;
import io.github.paulpope.lingonova.core.usecases.commands.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllUsersHandler implements Query<GetAllUsersQuery, List<UserSummary>> {
    private final UsersRepository usersRepository;
    private final UserSummaryMapper userSummaryMapper;

    @Override
    public List<UserSummary> handle(GetAllUsersQuery input) {
        List<UserSummary> usersDto;

        if (input.role() != null){
            usersDto = userSummaryMapper.fromListToSummaries(usersRepository.findAllByRole(input.role()));
        }else {
            usersDto = userSummaryMapper.fromListToSummaries(usersRepository.findAll());
        }

        return usersDto;
    }
}
