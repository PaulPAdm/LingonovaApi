package io.github.paulpope.lingonova.learningcontent.dto;

import io.github.paulpope.lingonova.core.dto.Dto;

import java.util.List;


public record WordDto(
        Long id,
        String word,
        String context,
        List<String> translations
) implements Dto {
}
