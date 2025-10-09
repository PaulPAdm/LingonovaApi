package io.github.paulpope.lingonova.adminapp.api.dto;

public record NewUserResponse(
        Long id,
        String email,
        String password
) {
}
