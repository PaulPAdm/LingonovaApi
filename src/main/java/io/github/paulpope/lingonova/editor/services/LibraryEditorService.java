package io.github.paulpope.lingonova.editor.services;

import io.github.paulpope.lingonova.editor.dto.requests.LessonCreateRequest;
import io.github.paulpope.lingonova.editor.dto.requests.WordCreateRequest;
import io.github.paulpope.lingonova.editor.dto.requests.exerciseCreateRequests.ExerciseCreateRequest;
import io.github.paulpope.lingonova.editor.dto.mappers.entities.ExerciseEntityMapper;
import io.github.paulpope.lingonova.editor.dto.mappers.entities.LessonEntityMapper;
import io.github.paulpope.lingonova.editor.dto.mappers.entities.WordsEntityMapper;
import io.github.paulpope.lingonova.library.repositories.ExercisesRepository;
import io.github.paulpope.lingonova.library.repositories.LessonsRepository;
import io.github.paulpope.lingonova.library.repositories.WordsRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class LibraryEditorService {
    private final LessonsRepository lessonsRepository;
    private final WordsRepository wordsRepository;
    private final ExercisesRepository exercisesRepository;
    private final WordsEntityMapper wordsEntityFactory;
    private final ExerciseEntityMapper exerciseEntityMapper;
    private final LessonEntityMapper lessonEntityFactory;

    public LibraryEditorService(
            LessonsRepository lessonsRepository,
            WordsRepository wordsRepository,
            ExercisesRepository exercisesRepository,
            LessonEntityMapper lessonEntityFactory,
            WordsEntityMapper wordsEntityFactory,
            ExerciseEntityMapper exerciseEntityMapper) {
        this.lessonsRepository = lessonsRepository;
        this.lessonEntityFactory = lessonEntityFactory;
        this.wordsEntityFactory = wordsEntityFactory;
        this.exerciseEntityMapper = exerciseEntityMapper;
        this.wordsRepository = wordsRepository;
        this.exercisesRepository = exercisesRepository;
    }

    public void createWord(WordCreateRequest wordCreateRequest, MultipartFile image) {
        var word = wordsEntityFactory.from(wordCreateRequest);
        wordsRepository.save(word);
    }

    public void createExercise(ExerciseCreateRequest exerciseCreateRequest) {
        var exercise = exerciseEntityMapper.from(exerciseCreateRequest);
        exercisesRepository.save(exercise);
    }

    public void createLesson(LessonCreateRequest lessonCreateRequest) {
        var lesson = lessonEntityFactory.from(lessonCreateRequest);
        lessonsRepository.save(lesson);
    }
}