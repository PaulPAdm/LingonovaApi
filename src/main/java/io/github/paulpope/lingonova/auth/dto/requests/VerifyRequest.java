package io.github.paulpope.lingonova.auth.dto.requests;

import lombok.Data;

@Data
public class VerifyRequest {
    private String email;
    private String verifyCode;
}
