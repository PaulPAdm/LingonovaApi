package io.github.paulpope.lingonova.editor.dto.mappers.entities;

import io.github.paulpope.lingonova.core.dto.requests.EntityMapper;
import io.github.paulpope.lingonova.editor.dto.requests.WordCreateRequest;
import io.github.paulpope.lingonova.library.entities.Word;
import org.springframework.stereotype.Component;


@Component
public class WordsEntityMapper implements EntityMapper<WordCreateRequest, Word> {
    @Override
    public Word from(WordCreateRequest request) {
        return new Word(
                request.id(),
                request.word(),
                request.context(),
                String.format("words_images/word_%d.png", request.id()),
                request.languageLevel(),
                request.difficultyScore(),
                request.language(),
                fromList(request.translations())
        );
    }
}
