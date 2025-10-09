package io.github.paulpope.lingonova.adminapp.usecases.commands;

public record SignUpAdminCommand(
        String email,
        String password
) {
}
