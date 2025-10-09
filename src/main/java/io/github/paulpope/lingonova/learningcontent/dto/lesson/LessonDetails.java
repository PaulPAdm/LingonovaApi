package io.github.paulpope.lingonova.learningcontent.dto.lesson;

import io.github.paulpope.lingonova.core.dto.Dto;
import io.github.paulpope.lingonova.learningcontent.dto.exercises.ExerciseSummary;

import java.util.List;


public record LessonDetails(
        Long id,
        int number,
        String title,
        int iconId,
        List<ExerciseSummary> exercises
) implements Dto { }
