package io.github.paulpope.lingonova.auth.dto.requests;


public record VerifyRequest(
        String email,
        String verifyCode
) { }
