package io.github.paulpope.lingonova.editor.dto.mappers.entities;

import io.github.paulpope.lingonova.core.dto.requests.EntityMapper;
import io.github.paulpope.lingonova.editor.dto.requests.LessonCreateRequest;
import io.github.paulpope.lingonova.library.entities.Exercise;
import io.github.paulpope.lingonova.library.entities.Lesson;
import io.github.paulpope.lingonova.library.repositories.CoursesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LessonEntityMapper implements EntityMapper<LessonCreateRequest, Lesson> {
    private final ExerciseEntityMapper exerciseEntityMapper;
    private final WordsEntityMapper wordsEntityMapper;
    private final CoursesRepository coursesRepository;

    @Autowired
    public LessonEntityMapper(
            ExerciseEntityMapper exerciseEntityMapper,
            WordsEntityMapper wordsEntityMapper,
            CoursesRepository coursesRepository
    ) {
        this.exerciseEntityMapper = exerciseEntityMapper;
        this.wordsEntityMapper = wordsEntityMapper;
        this.coursesRepository = coursesRepository;
    }

    @Override
    public Lesson from(LessonCreateRequest request) {
        Lesson lesson = new Lesson(
                request.id(),
                request.number(),
                request.title(),
                String.format("lesson_icons/lesson_%d.png", request.number()),//TODO Нормальное создание
                wordsEntityMapper.fromList(request.words()),
                exerciseEntityMapper.fromList(request.exercises()),
                coursesRepository.getReferenceById(request.courseId())
        );

        for (Exercise exercise : lesson.getExercises()) {
            exercise.setLesson(lesson);
        }

        return lesson;
    }
}
