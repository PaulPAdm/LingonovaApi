package io.github.paulpope.lingonova.auth.usecases.commands;

public record VerifyUserCommand(
        String email,
        String code
){ }
