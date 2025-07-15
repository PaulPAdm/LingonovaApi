package io.github.paulpope.temulang.library.dto.factories;

import io.github.paulpope.temulang.library.dto.responses.WordResponse;
import io.github.paulpope.temulang.library.entities.Word;
import org.springframework.beans.factory.annotation.Autowired;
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

    @Override
    public List<WordResponse> fromList(List<Word> words) {
        List<WordResponse> responses = new ArrayList<>();
        for (Word word : words) {
            responses.add(from(word));
        }
        return responses;
    }
}
