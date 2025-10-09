package io.github.paulpope.lingonova.auth.usecases.commands;

import io.github.paulpope.lingonova.auth.AppType;

public record LoginCommand(
        String email,
        String passwordHash,
        AppType appType
) { }
