package io.github.paulpope.lingonova.adminapp.usecases.commands;

public record SignUpCreatorCommand(
        String email,
        String password
) {
}
