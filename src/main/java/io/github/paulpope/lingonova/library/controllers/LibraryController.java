package io.github.paulpope.lingonova.library.controllers;

import io.github.paulpope.lingonova.library.dto.responses.LessonResponse;
import io.github.paulpope.lingonova.library.services.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//TODO: Свои ошибки

@RestController
@RequestMapping("/api/library")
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

    @GetMapping("/lesson/{lessonNumber}")
    public LessonResponse findLessonByLessonNumber(@PathVariable int lessonNumber) {
        return libraryService.findLessonByNumber(lessonNumber);
    }

    @GetMapping("/lesson/image/{imageName}")
    public ResponseEntity<byte[]> findLessonByImageName(@PathVariable String imageName) {
        return libraryService.getLessonImage(imageName);
    }
}