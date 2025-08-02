package io.github.paulpope.lingonova.library.entities.factories;

import io.github.paulpope.lingonova.editor.dto.requests.exerciseCreateRequests.ExerciseCreateRequest;
import io.github.paulpope.lingonova.editor.dto.requests.exerciseCreateRequests.MatchWordsExerciseCreateRequest;
import io.github.paulpope.lingonova.library.entities.Exercise;
import io.github.paulpope.lingonova.library.entities.MatchExercise;
import io.github.paulpope.lingonova.library.entities.NewWordsExercise;
import org.springframework.stereotype.Component;

@Component
public class ExerciseEntityFactory implements EntityFactory<ExerciseCreateRequest, Exercise> {

    @Override
    public Exercise from(ExerciseCreateRequest request) {
        switch (request) {
            case MatchWordsExerciseCreateRequest exercise -> {
                return new MatchExercise(exercise.getId(), null);
            }
            case NewWordsExercise exercise -> {
                return new NewWordsExercise(exercise.getId(), null);
            }
            default -> {
                throw new UnsupportedOperationException("Not supported yet.");
            }

        }
    }

}
