package io.github.paulpope.lingonova.library.entities.factories;

import io.github.paulpope.lingonova.library.ExerciseType;
import io.github.paulpope.lingonova.library.dto.requests.exerciseCreateRequests.ExerciseCreateRequest;
import io.github.paulpope.lingonova.library.dto.requests.exerciseCreateRequests.MatchWordsExerciseCreateRequest;
import io.github.paulpope.lingonova.library.entities.Exercise;
import io.github.paulpope.lingonova.library.entities.MatchExercise;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ExerciseEntityFactory implements EntityFactory<ExerciseCreateRequest, Exercise> {

    @Override
    public Exercise from(ExerciseCreateRequest request) {
        switch (request) {
            case MatchWordsExerciseCreateRequest exercise -> {
                return new MatchExercise(exercise.getId(), null , ExerciseType.MATCH_WORDS, LocalDateTime.now());
            }
            default -> {
                throw new UnsupportedOperationException("Not supported yet.");
            }

        }
    }

}
