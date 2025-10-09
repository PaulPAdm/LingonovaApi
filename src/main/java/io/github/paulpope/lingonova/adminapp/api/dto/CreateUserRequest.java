package io.github.paulpope.lingonova.adminapp.api.dto;

public record CreateUserRequest(
        String email,
        String password
) {
}
