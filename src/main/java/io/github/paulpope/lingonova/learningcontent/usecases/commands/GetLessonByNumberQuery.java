package io.github.paulpope.lingonova.learningcontent.usecases.commands;

public record GetLessonByNumberQuery(
        int number,
        long courseId
) {
}
