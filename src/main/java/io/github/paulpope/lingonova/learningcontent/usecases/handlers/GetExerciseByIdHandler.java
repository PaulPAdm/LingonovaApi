package io.github.paulpope.lingonova.learningcontent.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Query;
import io.github.paulpope.lingonova.learningcontent.dto.exercises.ExerciseDto;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.exercises.ExerciseDetailsMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Exercise;
import io.github.paulpope.lingonova.learningcontent.exceptions.ExerciseNotFoundException;
import io.github.paulpope.lingonova.learningcontent.repositories.ExercisesRepository;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetExerciseByIdQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetExerciseByIdHandler implements Query<GetExerciseByIdQuery, ExerciseDto> {
    private final ExercisesRepository ExercisesRepository;
    private final ExerciseDetailsMapper mapper;

    @Override
    public ExerciseDto handle(GetExerciseByIdQuery input) {
        Exercise exercise = ExercisesRepository.findById(input.id()).orElseThrow(ExerciseNotFoundException::new);

        return mapper.toDetails(exercise);
    }
}
