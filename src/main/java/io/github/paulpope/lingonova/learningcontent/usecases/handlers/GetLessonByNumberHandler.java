package io.github.paulpope.lingonova.learningcontent.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Command;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonDetails;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.lessons.LessonDetailsMapper;
import io.github.paulpope.lingonova.learningcontent.exceptions.LessonNotFoundException;
import io.github.paulpope.lingonova.learningcontent.repositories.LessonsRepository;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetLessonByNumberQuery;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetLessonByNumberHandler implements Command<GetLessonByNumberQuery, LessonDetails> {
        private final LessonsRepository lessonsRepository;
        private final LessonDetailsMapper lessonMapper;

    @Override
    public LessonDetails handle(GetLessonByNumberQuery input) {
        val lesson = lessonsRepository.findLessonByNumberAndCourseId(input.number(), input.courseId()).orElseThrow(LessonNotFoundException::new);

        return lessonMapper.toDetails(lesson);
    }
}
