package io.github.paulpope.lingonova.editor.api.dto.requests;

import io.github.paulpope.lingonova.learningcontent.Language;
import io.github.paulpope.lingonova.learningcontent.LanguageLevel;

import java.util.List;

public record WordCreateRequest(
        String word,
        String context,
        LanguageLevel languageLevel,
        Float difficultyScore,
        Language language
) {
}
