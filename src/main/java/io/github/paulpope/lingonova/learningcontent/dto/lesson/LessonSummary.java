package io.github.paulpope.lingonova.learningcontent.dto.lesson;

import io.github.paulpope.lingonova.core.dto.Dto;

public record LessonSummary(
        Long id,
        int number,
        String title
) implements Dto {
}
