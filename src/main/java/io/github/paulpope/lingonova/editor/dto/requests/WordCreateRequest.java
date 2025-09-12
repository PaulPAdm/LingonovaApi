package io.github.paulpope.lingonova.editor.dto.requests;

import io.github.paulpope.lingonova.library.Language;
import io.github.paulpope.lingonova.library.LanguageLevel;
import io.github.paulpope.lingonova.core.dto.requests.Request;

import java.util.List;

public record WordCreateRequest(
        Long id,
        String word,
        String context,
        LanguageLevel languageLevel,
        Float difficultyScore,
        Language language,
        List<WordCreateRequest> translations
) implements Request {
}
