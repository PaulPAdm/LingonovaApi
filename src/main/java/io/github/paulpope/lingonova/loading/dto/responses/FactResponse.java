package io.github.paulpope.lingonova.loading.dto.responses;

import io.github.paulpope.lingonova.loading.entities.Fact;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@AllArgsConstructor
public class FactResponse {
    private String fact;
}
