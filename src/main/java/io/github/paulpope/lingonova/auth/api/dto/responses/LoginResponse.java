package io.github.paulpope.lingonova.auth.api.dto.responses;


public record LoginResponse(
        String email,
        String token
) { }
