package io.github.paulpope.lingonova.auth.api.dto.requests;


public record VerifyRequest(
        String email,
        String verifyCode
) { }
