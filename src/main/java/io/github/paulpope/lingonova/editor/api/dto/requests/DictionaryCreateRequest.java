package io.github.paulpope.lingonova.editor.api.dto.requests;

import io.github.paulpope.lingonova.learningcontent.Language;

public record DictionaryCreateRequest(
        Language firstLanguage,
        Language secondLanguage
) {
}
