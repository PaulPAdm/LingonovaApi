package io.github.paulpope.lingonova.library.entities.factories;

import io.github.paulpope.lingonova.library.dto.requests.WordCreateRequest;
import io.github.paulpope.lingonova.library.entities.Word;
import org.springframework.stereotype.Component;



@Component
public class WordsEntityFactory implements EntityFactory<WordCreateRequest, Word> {
    @Override
    public Word from(WordCreateRequest request) {
        return new Word(
                request.getId(),
                request.getWord(),
                request.getContext(),
                request.getLanguageLevel(),
                request.getDifficultyScore(),
                request.getLanguage(),
                fromList(request.getTranslations())
        );
    }
}
