package io.github.paulpope.temulang.loading.services;

import io.github.paulpope.temulang.loading.repositories.FactsRepository;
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

    public List<String> getRandomFacts(String language) {
       var facts = factsRepository.find5RandomFactsByLanguage(language);

       List<String> stringFacts = new ArrayList<>();
       for (var fact : facts) {
           stringFacts.add(fact.getFact());
       }
       return stringFacts;
    }
}
