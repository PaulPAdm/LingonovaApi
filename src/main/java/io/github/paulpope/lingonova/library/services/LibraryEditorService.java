package io.github.paulpope.lingonova.library.services;

import io.github.paulpope.lingonova.library.dto.requests.LessonCreateRequest;
import io.github.paulpope.lingonova.library.dto.requests.WordCreateRequest;
import io.github.paulpope.lingonova.library.entities.Lesson;
import io.github.paulpope.lingonova.library.entities.Word;
import io.github.paulpope.lingonova.library.entities.factories.ExerciseEntityFactory;
import io.github.paulpope.lingonova.library.entities.factories.LessonEntityFactory;
import io.github.paulpope.lingonova.library.entities.factories.WordsEntityFactory;
import io.github.paulpope.lingonova.library.repositories.LessonsRepository;
import org.springframework.stereotype.Service;

@Service
public class LibraryEditorService {
    private final LessonEntityFactory lessonEntityFactory;
    private final LessonsRepository lessonsRepository;

    public LibraryEditorService(
            LessonsRepository lessonsRepository,
            LessonEntityFactory lessonEntityFactory,
            WordsEntityFactory wordsEntityFactory,
            ExerciseEntityFactory exerciseEntityFactory

    ) {
        this.lessonsRepository = lessonsRepository;
        this.lessonEntityFactory = lessonEntityFactory;
    }

    public void createLesson(LessonCreateRequest request) {
        Lesson lesson = lessonEntityFactory.from(request); //TODO: Переписать EditorApi
        lessonsRepository.save(lesson); //TODO отделить от Library, Сделать добавление картинок с запроса
    }
}
