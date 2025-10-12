package io.github.paulpope.lingonova.editor.usecases.commands;

import io.github.paulpope.lingonova.learningcontent.Language;

public record CreateDictionaryCommand(
        Language firstLanguage,
        Language secondLanguage
) {
}
