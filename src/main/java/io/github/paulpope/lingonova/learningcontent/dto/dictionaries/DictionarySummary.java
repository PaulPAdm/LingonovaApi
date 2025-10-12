package io.github.paulpope.lingonova.learningcontent.dto.dictionaries;

import io.github.paulpope.lingonova.core.dto.Dto;
import io.github.paulpope.lingonova.learningcontent.Language;

public record DictionarySummary(
        long id,
        Language firstLanguage,
        Language secondLanguage,
        int translatesCount

) implements Dto {
}
