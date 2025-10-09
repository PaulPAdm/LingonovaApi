package io.github.paulpope.lingonova.auth.usecases.commands;

import io.github.paulpope.lingonova.auth.Role;

public record GetAllUsersQuery(
        Role role
) {
    public GetAllUsersQuery() {
        this(null);
    }
}
