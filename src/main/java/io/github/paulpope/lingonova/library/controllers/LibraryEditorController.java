package io.github.paulpope.lingonova.library.controllers;

import io.github.paulpope.lingonova.library.dto.requests.LessonCreateRequest;
import io.github.paulpope.lingonova.library.services.LibraryEditorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/editor")
public class LibraryEditorController {
    private final LibraryEditorService libraryEditorService;

    @Autowired
    LibraryEditorController(LibraryEditorService libraryEditorService) {
        this.libraryEditorService = libraryEditorService;
    }

    @PostMapping("/create/lesson")
    public void createLesson(@RequestBody LessonCreateRequest request) {
        libraryEditorService.createLesson(request);
    }
}
