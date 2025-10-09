package io.github.paulpope.lingonova.loading.services;

import io.github.paulpope.lingonova.learningcontent.Language;
import io.github.paulpope.lingonova.loading.dto.responses.FactResponse;
import io.github.paulpope.lingonova.loading.repositories.FactsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

//TODO: По аналогии с остальными
@Service
public class InformationService {
    private final FactsRepository factsRepository;

    @Autowired
    public InformationService(FactsRepository factsRepository) {
        this.factsRepository = factsRepository;
    }

    public FactResponse getRandomFact(Language language) {
        var fact = factsRepository.findRandomFactByLanguage(language.name());
        return new FactResponse(fact.getFact());
    }

    public List<FactResponse> getRandomFacts(Language language) {
        var facts = factsRepository.find5RandomFactsByLanguage(language.name());

        List<FactResponse> stringFacts = new ArrayList<>();
        for (var fact : facts) {
            stringFacts.add(new FactResponse(fact.getFact()));
        }
        return stringFacts;
    }
}
