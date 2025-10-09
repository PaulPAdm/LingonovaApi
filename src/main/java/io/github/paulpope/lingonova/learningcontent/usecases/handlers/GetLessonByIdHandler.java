package io.github.paulpope.lingonova.learningcontent.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Query;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.lessons.LessonDetailsMapper;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetLessonByIdQuery;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonDetails;
import io.github.paulpope.lingonova.learningcontent.exceptions.LessonNotFoundException;
import io.github.paulpope.lingonova.learningcontent.repositories.LessonsRepository;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetLessonByIdHandler implements Query<GetLessonByIdQuery, LessonDetails> {
    private final LessonsRepository lessonsRepository;
    private final LessonDetailsMapper lessonMapper;

    @Override
    public LessonDetails handle(GetLessonByIdQuery input) {
        val lesson = lessonsRepository.findLessonById(input.id()).orElseThrow(LessonNotFoundException::new);

        return lessonMapper.toDetails(lesson);
    }
}
