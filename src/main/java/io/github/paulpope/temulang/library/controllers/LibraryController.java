package io.github.paulpope.temulang.library.controllers;

import io.github.paulpope.temulang.library.dto.LessonResponse;
import io.github.paulpope.temulang.library.dto.WordResponse;
import io.github.paulpope.temulang.library.services.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//TODO: Свои ошибки

@RestController
@RequestMapping("api/library")
public class LibraryController {
    private final LibraryService libraryService;

    @Autowired
    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/lessons/get-all")
    public List<LessonResponse> findAllByBookId() {
        return libraryService.getAllLessons();
    }

    @GetMapping("/lesson/{lessonId}")
    public List<WordResponse> findAllWordsByLessonId(@PathVariable Long lessonId) {
        return null;
    }
}
