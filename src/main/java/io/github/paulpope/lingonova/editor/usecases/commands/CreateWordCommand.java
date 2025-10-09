package io.github.paulpope.lingonova.editor.usecases.commands;

import io.github.paulpope.lingonova.learningcontent.Language;
import io.github.paulpope.lingonova.learningcontent.LanguageLevel;

public record CreateWordCommand(
        String word,
        String context,
        int imageId,
        LanguageLevel languageLevel,
        float difficulty,
        Language language
) {
    public CreateWordCommand(String word, Language language, LanguageLevel languageLevel,  float difficulty ) {
        this(word, "default context", 0, languageLevel, difficulty, language);
    }
}
