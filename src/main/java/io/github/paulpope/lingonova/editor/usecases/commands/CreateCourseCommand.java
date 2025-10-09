package io.github.paulpope.lingonova.editor.usecases.commands;

import io.github.paulpope.lingonova.learningcontent.Language;

public record CreateCourseCommand(
        String title,
        String description,
        Language sourceLanguage,
        Language targetLanguage,
        Long dictionaryId
) {
}
