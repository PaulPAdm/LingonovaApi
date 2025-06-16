package io.github.paulpope.temulang.auth.dto.responses;

import io.github.paulpope.temulang.auth.entities.UnverifiedUser;
import lombok.*;


@Data
@AllArgsConstructor
public class RegisterResponse {
    private String message;
}
