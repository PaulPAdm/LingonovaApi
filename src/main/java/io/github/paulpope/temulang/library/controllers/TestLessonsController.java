package io.github.paulpope.temulang.library.controllers;

import io.github.paulpope.temulang.library.repositories.LessonsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("api/library/")
public class TestLessonsController {
    private final LessonsRepository lessonsRepository;

    @Autowired
    public TestLessonsController(LessonsRepository lessonsRepository) {
        this.lessonsRepository = lessonsRepository;
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(lessonsRepository.findAll());
    }
}
