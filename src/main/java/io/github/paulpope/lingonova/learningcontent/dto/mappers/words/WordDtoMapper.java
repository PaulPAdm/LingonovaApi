package io.github.paulpope.lingonova.learningcontent.dto.mappers.words;

import io.github.paulpope.lingonova.learningcontent.dto.WordDto;
import io.github.paulpope.lingonova.learningcontent.entities.Word;
import org.springframework.stereotype.Component;

@Component
public class WordDtoMapper implements WordDetailsMapper {

    @Override
    public WordDto toDetails(Word word) {
        return new WordDto(
                word.getId(),
                word.getWord(),
                word.getContext(),
                word.getTranslationsString()
        );
    }
}
