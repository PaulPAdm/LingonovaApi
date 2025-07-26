package io.github.paulpope.lingonova.library.dto.requests.exerciseCreateRequests;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.paulpope.lingonova.library.dto.requests.Request;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.MINIMAL_CLASS,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
public interface ExerciseCreateRequest extends Request { }
