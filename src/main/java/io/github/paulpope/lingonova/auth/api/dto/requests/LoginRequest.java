package io.github.paulpope.lingonova.auth.api.dto.requests;


import io.github.paulpope.lingonova.auth.AppType;
import io.github.paulpope.lingonova.auth.Role;

public record LoginRequest(
        String email,
        String password,
        AppType appType
){ }
