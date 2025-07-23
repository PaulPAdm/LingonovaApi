package io.github.paulpope.lingonova.auth.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SendVerifyMailResponse {
    private String email;
    private String massage;
}
