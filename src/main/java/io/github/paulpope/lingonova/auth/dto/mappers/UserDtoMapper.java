package io.github.paulpope.lingonova.auth.dto.mappers;

import io.github.paulpope.lingonova.auth.dto.UserSummary;
import io.github.paulpope.lingonova.auth.entities.User;
import org.springframework.stereotype.Component;

@Component
public class UserDtoMapper implements UserSummaryMapper{
    @Override
    public UserSummary toSummary(User entity) {
        return new UserSummary(
                entity.getId(),
                entity.getEmail()
        );
    }
}
