package io.github.paulpope.lingonova.loading.controllers;

import io.github.paulpope.lingonova.library.Language;
import io.github.paulpope.lingonova.loading.dto.responses.FactResponse;
import io.github.paulpope.lingonova.loading.entities.Fact;
import io.github.paulpope.lingonova.loading.services.InformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//TODO: По аналогии с остальными
@RestController
@RequestMapping("/api")
public class InformationController {
    private final InformationService informationService;
    
    @Autowired
    public InformationController(InformationService informationService) {
        this.informationService = informationService;
    }

    @GetMapping("/facts/get-random-fact/{language}")
    public FactResponse getRandomFact(@PathVariable Language language) {
        return informationService.getRandomFact(language);
    }
    
    @GetMapping("/facts/get-5-random-facts/{language}")
    public List<FactResponse> findAllByLanguage(@PathVariable Language language) {
        return informationService.getRandomFacts(language);
    }
}
