package io.github.paulpope.lingonova.learningcontent.dto.mappers.dictionaries;

import io.github.paulpope.lingonova.learningcontent.dto.dictionaries.DictionaryDetails;
import io.github.paulpope.lingonova.learningcontent.dto.dictionaries.DictionarySummary;
import io.github.paulpope.lingonova.learningcontent.entities.Dictionary;
import org.springframework.stereotype.Component;

@Component
public class DictionaryDtoMapper implements DictionarySummaryMapper, DictionaryDetailsMapper {
    @Override
    public DictionarySummary toSummary(Dictionary entity) {
        return new DictionarySummary(
                entity.getId(),
                entity.getFirstLanguage(),
                entity.getSecondLanguage(),
                entity.getTranslations().size()
        );
    }

    @Override
    public DictionaryDetails toDetails(Dictionary entity) {
        return new DictionaryDetails(
                entity.getId(),
                entity.getFirstLanguage(),
                entity.getSecondLanguage(),
                entity.getTranslations().size()
        );
    }
}
