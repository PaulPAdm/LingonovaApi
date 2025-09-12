package io.github.paulpope.lingonova.library.dto.mappers.responses;

import io.github.paulpope.lingonova.core.dto.responses.ResponseMapper;
import io.github.paulpope.lingonova.library.dto.responses.WordResponse;
import io.github.paulpope.lingonova.library.entities.Word;
import org.springframework.stereotype.Component;

@Component
public class WordResponseMapper implements ResponseMapper<WordResponse, Word> {

    @Override
    public WordResponse from(Word word) {
        return new WordResponse(
                word.getWord(),
                word.getContext(),
                word.getTranslationsString()
        );
    }
}
