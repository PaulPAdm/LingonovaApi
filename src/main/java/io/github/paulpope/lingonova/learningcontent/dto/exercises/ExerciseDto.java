package io.github.paulpope.lingonova.learningcontent.dto.exercises;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.paulpope.lingonova.core.dto.Dto;
import io.github.paulpope.lingonova.learningcontent.ExerciseType;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.MINIMAL_CLASS,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
public interface ExerciseDto extends Dto {
    Long id();
    ExerciseType exerciseType();
}