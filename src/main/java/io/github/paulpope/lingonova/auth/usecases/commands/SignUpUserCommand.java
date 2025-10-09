package io.github.paulpope.lingonova.auth.usecases.commands;

public record SignUpUserCommand(
        String email,
        String password
) {
}
