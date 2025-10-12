package io.github.paulpope.lingonova.editor.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Command;
import io.github.paulpope.lingonova.editor.usecases.commands.CreateDictionaryCommand;
import io.github.paulpope.lingonova.learningcontent.dto.dictionaries.DictionarySummary;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.dictionaries.DictionarySummaryMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Dictionary;
import io.github.paulpope.lingonova.learningcontent.exceptions.AlreadyExistException;
import io.github.paulpope.lingonova.learningcontent.repositories.DictionaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateDictionaryHandler implements Command<CreateDictionaryCommand, DictionarySummary> {
    private final DictionaryRepository dictionaryRepository;
    private final DictionarySummaryMapper mapper;

    @Override
    public DictionarySummary handle(CreateDictionaryCommand input) {
        if (dictionaryRepository.existsByFirstLanguageAndSecondLanguage(input.firstLanguage(), input.secondLanguage())) {
            throw new AlreadyExistException("dictionary already exists");
        }

        Dictionary dictionary = new Dictionary(input.firstLanguage(), input.secondLanguage());
        return mapper.toSummary(dictionaryRepository.save(dictionary));
    }
}
