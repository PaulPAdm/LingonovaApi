package io.github.paulpope.lingonova.editor.dto.requests;

import io.github.paulpope.lingonova.library.Language;
import io.github.paulpope.lingonova.library.LanguageLevel;
import io.github.paulpope.lingonova.core.dto.requests.Request;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class WordCreateRequest implements Request {
    private Long id;

    private String word;

    private String context;

    private LanguageLevel languageLevel;

    private Float difficultyScore;

    private Language language;

    // Можно передавать id уже существующих слов-переводов
    private List<WordCreateRequest> translations;
}
