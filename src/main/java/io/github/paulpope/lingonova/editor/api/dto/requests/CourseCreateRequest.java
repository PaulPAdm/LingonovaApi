package io.github.paulpope.lingonova.editor.api.dto.requests;

import io.github.paulpope.lingonova.learningcontent.Language;

public record CourseCreateRequest(
        Long dictionaryId,
        String title,
        String description,
        Language sourceLanguage,
        Language targetLanguage
        ) {

}
