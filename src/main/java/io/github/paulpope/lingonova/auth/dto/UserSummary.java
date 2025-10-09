package io.github.paulpope.lingonova.auth.dto;

import io.github.paulpope.lingonova.core.dto.Dto;

public record UserSummary(
        Long id,
        String email
) implements Dto {
}
