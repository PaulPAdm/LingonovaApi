package io.github.paulpope.temulang.library.dto.responses;

import io.github.paulpope.temulang.library.entities.Word;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class WordResponse implements Response {
    private String word;
    private String context;
    private List<String> translations;
}
