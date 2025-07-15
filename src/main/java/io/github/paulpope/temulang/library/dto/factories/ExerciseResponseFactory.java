package io.github.paulpope.temulang.library.dto.factories;

import io.github.paulpope.temulang.library.dto.responses.exercises.ExerciseResponse;
import io.github.paulpope.temulang.library.dto.responses.exercises.MatchExerciseResponse;
import io.github.paulpope.temulang.library.entities.Exercise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ExerciseResponseFactory implements ResponseFactory<ExerciseResponse, Exercise> {
    private final WordResponseFactory responseFactory;

    @Autowired
    public ExerciseResponseFactory(WordResponseFactory responseFactory) {
        this.responseFactory = responseFactory;
    }

    @Override
    public ExerciseResponse from(Exercise exercise) {
        switch (exercise.getType()) {
            case MATCH_WORDS -> {

                return new MatchExerciseResponse(responseFactory.fromList(exercise.getLesson().getNewWords()));
            }
            case NEW_WORDS_CARDS, FLIP_FLOP_CARDS -> {
                throw new UnsupportedOperationException("Not supported yet.");
            }
            default -> throw new UnsupportedOperationException("Not supported yet.");
        }
    }

    @Override
    public List<ExerciseResponse> fromList(List<Exercise> exercises) {
        List<ExerciseResponse> exercisesResponse = new ArrayList<>();
        for (Exercise exercise : exercises) {
            exercisesResponse.add(from(exercise));
        }
        return exercisesResponse;
    }
}
