package io.github.paulpope.lingonova.learningcontent.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Query;
import io.github.paulpope.lingonova.learningcontent.dto.dictionaries.DictionaryDetails;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.dictionaries.DictionaryDetailsMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Dictionary;
import io.github.paulpope.lingonova.learningcontent.exceptions.DictionaryNotFoundException;
import io.github.paulpope.lingonova.learningcontent.repositories.DictionaryRepository;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetDictionaryByIdQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetDictionaryByIdHandler implements Query<GetDictionaryByIdQuery, DictionaryDetails> {
    private final DictionaryRepository dictionaryRepository;
    private final DictionaryDetailsMapper mapper;

    @Override
    public DictionaryDetails handle(GetDictionaryByIdQuery input) {
        Dictionary newDictionary = dictionaryRepository.findById(input.id()).orElseThrow(DictionaryNotFoundException::new);

        return mapper.toDetails(dictionaryRepository.save(newDictionary));
    }
}
