package io.github.paulpope.lingonova.library.dto.responses;

import io.github.paulpope.lingonova.core.dto.responses.Response;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;


public record WordResponse(
        String word,
        String context,
        List<String> translations
) implements Response {
}
