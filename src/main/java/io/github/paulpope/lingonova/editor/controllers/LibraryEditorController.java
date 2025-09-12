package io.github.paulpope.lingonova.editor.controllers;

import io.github.paulpope.lingonova.editor.dto.requests.LessonCreateRequest;
import io.github.paulpope.lingonova.editor.dto.requests.WordCreateRequest;
import io.github.paulpope.lingonova.editor.dto.requests.exerciseCreateRequests.ExerciseCreateRequest;
import io.github.paulpope.lingonova.editor.services.LibraryEditorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/editor")
public class LibraryEditorController {
    private final LibraryEditorService libraryEditorService;

    @Autowired
    LibraryEditorController(LibraryEditorService libraryEditorService) {
        this.libraryEditorService = libraryEditorService;
    }

    @PostMapping("/create/lesson")
    public ResponseEntity<?> createLesson(@RequestBody LessonCreateRequest request) {
        libraryEditorService.createLesson(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/create/exercise")
    public ResponseEntity<?> createExercise(@RequestBody ExerciseCreateRequest request) {
        libraryEditorService.createExercise(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping(
            path = "/create/word",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> createWord(
            @RequestPart("metadata") WordCreateRequest request,
            @RequestPart("image") MultipartFile image
    ) {
        libraryEditorService.createWord(request, image);
        return ResponseEntity.ok().build();
    }
}
