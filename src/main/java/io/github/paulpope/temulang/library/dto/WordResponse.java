package io.github.paulpope.temulang.library.dto;

import io.github.paulpope.temulang.library.entities.Word;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class WordResponse {
    private String word;
    private String context;
    private List<String> translations;

    public static WordResponse from(Word word) {
        return new WordResponse(
                word.getWord(),
                word.getContext(),
                word.getTranslationsString()
        );
    }

    public static List<WordResponse> fromWords(List<Word> words) {
        List<WordResponse> responses = new ArrayList<>();
        for (Word word : words) {
            responses.add(WordResponse.from(word));
        }
        return responses;
    }
}
