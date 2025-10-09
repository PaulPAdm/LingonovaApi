package io.github.paulpope.lingonova.editor.api.dto.requests.exerciseCreateRequests;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.MINIMAL_CLASS,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
public interface ExerciseCreateRequest {
}
