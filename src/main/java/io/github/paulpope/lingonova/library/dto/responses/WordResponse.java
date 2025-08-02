package io.github.paulpope.lingonova.library.dto.responses;

import io.github.paulpope.lingonova.core.dto.responses.Response;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class WordResponse implements Response {
    private String word;
    private String context;
    private List<String> translations;
}
