package io.github.paulpope.lingonova.auth.dto.responses;

public record SendVerifyMailResponse (
        String email,
        String massage
){}
