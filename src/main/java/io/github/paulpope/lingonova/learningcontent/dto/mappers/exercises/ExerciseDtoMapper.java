package io.github.paulpope.lingonova.learningcontent.dto.mappers.exercises;

import io.github.paulpope.lingonova.learningcontent.dto.exercises.ExerciseDto;
import io.github.paulpope.lingonova.learningcontent.dto.exercises.ExerciseSummary;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.words.WordDetailsMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Exercise;
import io.github.paulpope.lingonova.learningcontent.dto.exercises.MatchExerciseDto;
import io.github.paulpope.lingonova.learningcontent.dto.exercises.NewWordsExerciseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ExerciseDtoMapper implements ExerciseDetailsMapper, ExerciseSummaryMapper{
    private final WordDetailsMapper wordDtoMapper;

    @Override
    public ExerciseDto toDetails(Exercise exercise) {
        return switch (exercise.getType()) {
            case MATCH_WORDS ->
                    new MatchExerciseDto(
                            exercise.getId(),
                            exercise.getType(),
                            wordDtoMapper.fromListToDetails(exercise.getLesson().getNewWords())
                    );

            case NEW_WORDS_EXERCISE ->
                    new NewWordsExerciseDto(
                            exercise.getId(),
                            exercise.getType(),
                            wordDtoMapper.fromListToDetails(exercise.getLesson().getNewWords()));

            default -> throw new UnsupportedOperationException("Not supported yet.");
        };
    }

    @Override
    public ExerciseSummary toSummary(Exercise exercise) {
        return new ExerciseSummary(
                exercise.getId(),
                exercise.getType()
        );
    }
}
