package io.github.paulpope.temulang.auth.dto.requests;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
}
