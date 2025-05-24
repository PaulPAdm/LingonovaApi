package io.github.paulpope.temulang.library.controllers;

import io.github.paulpope.temulang.library.services.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("api/library")
public class LibraryController {
    private final LibraryService libraryService;

    @Autowired
    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/book/{bookId}/lessons")
    public ResponseEntity<?> findAllByBookId(@PathVariable int bookId) {
        try {
            return libraryService.getAllLessonsByBookId(bookId);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
