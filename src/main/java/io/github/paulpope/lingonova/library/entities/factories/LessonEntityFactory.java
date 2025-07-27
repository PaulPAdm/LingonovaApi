package io.github.paulpope.lingonova.library.entities.factories;

import io.github.paulpope.lingonova.library.dto.requests.LessonCreateRequest;
import io.github.paulpope.lingonova.library.entities.Exercise;
import io.github.paulpope.lingonova.library.entities.Lesson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LessonEntityFactory implements EntityFactory<LessonCreateRequest, Lesson> {
    private final ExerciseEntityFactory exerciseEntityFactory;
    private final WordsEntityFactory wordsEntityFactory;

    @Autowired
    public LessonEntityFactory(ExerciseEntityFactory exerciseEntityFactory, WordsEntityFactory wordsEntityFactory) {
        this.exerciseEntityFactory = exerciseEntityFactory;
        this.wordsEntityFactory = wordsEntityFactory;
    }

    @Override
    public Lesson from(LessonCreateRequest request) {
        Lesson lesson = new Lesson(
                request.getId(),
                request.getNumber(),
                request.getTitle(),
                "lesson_"+request.getNumber()+".png",//TODO Нормальное создание
                wordsEntityFactory.fromList(request.getWords()),
                exerciseEntityFactory.fromList(request.getExercises())
        );

        for (Exercise exercise : lesson.getExercises()) {
            exercise.setLesson(lesson);
        }

        return lesson;
    }
}
