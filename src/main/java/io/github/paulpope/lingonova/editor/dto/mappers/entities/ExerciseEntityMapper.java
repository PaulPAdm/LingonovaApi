package io.github.paulpope.lingonova.editor.dto.mappers.entities;

import io.github.paulpope.lingonova.core.dto.requests.EntityMapper;
import io.github.paulpope.lingonova.editor.dto.requests.exerciseCreateRequests.ExerciseCreateRequest;
import io.github.paulpope.lingonova.editor.dto.requests.exerciseCreateRequests.MatchWordsExerciseCreateRequest;
import io.github.paulpope.lingonova.library.entities.Exercise;
import io.github.paulpope.lingonova.library.entities.MatchExercise;
import io.github.paulpope.lingonova.library.entities.NewWordsExercise;
import org.springframework.stereotype.Component;

@Component
public class ExerciseEntityMapper implements EntityMapper<ExerciseCreateRequest, Exercise> {

    @Override
    public Exercise from(ExerciseCreateRequest request) {
        return switch (request) {
            case MatchWordsExerciseCreateRequest exercise -> new MatchExercise(exercise.id(), null);

            case NewWordsExercise exercise -> new NewWordsExercise(exercise.getId(), null);

            default -> throw new UnsupportedOperationException("Not supported yet.");
        };
    }
}
