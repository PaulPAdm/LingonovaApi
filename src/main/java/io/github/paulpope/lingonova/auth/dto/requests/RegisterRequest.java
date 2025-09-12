package io.github.paulpope.lingonova.auth.dto.requests;


public record RegisterRequest (
        String email,
        String password
) { }
