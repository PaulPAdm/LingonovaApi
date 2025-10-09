package io.github.paulpope.lingonova.auth.api.dto.requests;


public record RegisterRequest (
        String email,
        String password
) { }
