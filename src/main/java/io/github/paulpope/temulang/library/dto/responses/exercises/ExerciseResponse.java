package io.github.paulpope.temulang.library.dto.responses.exercises;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.paulpope.temulang.library.dto.responses.Response;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.MINIMAL_CLASS,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
public interface ExerciseResponse extends Response {
}