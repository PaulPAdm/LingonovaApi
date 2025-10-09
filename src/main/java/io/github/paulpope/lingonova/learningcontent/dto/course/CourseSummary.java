package io.github.paulpope.lingonova.learningcontent.dto.course;

import io.github.paulpope.lingonova.core.dto.Dto;
import io.github.paulpope.lingonova.learningcontent.Language;

public record CourseSummary(
        long id,
        String title,
        String description,
        Language sourceLanguage,
        Language targetLanguage
) implements Dto {
}
