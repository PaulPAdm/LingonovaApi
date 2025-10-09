package io.github.paulpope.lingonova.auth.usecases.commands;

public record ResendVerificationCodeCommand(
        String email
) { }
