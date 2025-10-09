package io.github.paulpope.lingonova.learningcontent.dto.course;

import io.github.paulpope.lingonova.core.dto.Dto;
import io.github.paulpope.lingonova.learningcontent.Language;
import io.github.paulpope.lingonova.learningcontent.dto.dictionaries.DictionarySummary;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonSummary;

import java.util.List;

public record CourseDetails(
        long id,
        String title,
        String description,
        Language sourceLanguage,
        Language targetLanguage,
        DictionarySummary dictionary,
        List<LessonSummary> lessons
) implements Dto { }
