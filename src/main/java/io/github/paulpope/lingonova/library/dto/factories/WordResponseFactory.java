package io.github.paulpope.lingonova.library.dto.factories;

import io.github.paulpope.lingonova.library.dto.responses.WordResponse;
import io.github.paulpope.lingonova.library.entities.Word;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class WordResponseFactory implements ResponseFactory<WordResponse, Word>{

    @Override
    public  WordResponse from(Word word) {
        return new WordResponse(
                word.getWord(),
                word.getContext(),
                word.getTranslationsString()
        );
    }
}
