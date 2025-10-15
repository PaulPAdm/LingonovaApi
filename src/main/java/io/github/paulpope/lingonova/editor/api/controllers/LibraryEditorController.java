package io.github.paulpope.lingonova.editor.api.controllers;

import io.github.paulpope.lingonova.editor.api.dto.requests.CourseCreateRequest;
import io.github.paulpope.lingonova.editor.api.dto.requests.DictionaryCreateRequest;
import io.github.paulpope.lingonova.editor.api.dto.requests.LessonCreateRequest;
import io.github.paulpope.lingonova.editor.api.dto.requests.WordCreateRequest;
import io.github.paulpope.lingonova.editor.usecases.commands.CreateCourseCommand;
import io.github.paulpope.lingonova.editor.usecases.commands.CreateDictionaryCommand;
import io.github.paulpope.lingonova.editor.usecases.commands.CreateLessonCommand;
import io.github.paulpope.lingonova.editor.usecases.commands.CreateWordCommand;
import io.github.paulpope.lingonova.editor.usecases.handlers.CreateCourseHandler;
import io.github.paulpope.lingonova.editor.usecases.handlers.CreateDictionaryHandler;
import io.github.paulpope.lingonova.editor.usecases.handlers.CreateLessonHandler;
import io.github.paulpope.lingonova.editor.usecases.handlers.CreateWordHandler;
import io.github.paulpope.lingonova.learningcontent.dto.WordDto;
import io.github.paulpope.lingonova.learningcontent.dto.course.CourseDetails;
import io.github.paulpope.lingonova.learningcontent.dto.course.CourseSummary;
import io.github.paulpope.lingonova.learningcontent.dto.dictionaries.DictionarySummary;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonDetails;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonSummary;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetCourseByIdQuery;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetLessonByIdQuery;
import io.github.paulpope.lingonova.learningcontent.usecases.handlers.GetCourseByIdHandler;
import io.github.paulpope.lingonova.learningcontent.usecases.handlers.GetLessonByIdHandler;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/editor")
@RequiredArgsConstructor
public class LibraryEditorController {
    private final CreateDictionaryHandler createDictionaryHandler;
    private final CreateCourseHandler createCourseHandler;
    private final CreateLessonHandler createLessonHandler;
    private final GetCourseByIdHandler getCourseByIdHandler;
    private final GetLessonByIdHandler getLessonByIdHandler;
    private final CreateWordHandler createWordHandler;

    @PostMapping("/dictionaries")
    public ResponseEntity<DictionarySummary> createDictionary(@RequestBody DictionaryCreateRequest request) {
        val command = new CreateDictionaryCommand(request.firstLanguage(), request.secondLanguage());

        DictionarySummary dictionaryDto = createDictionaryHandler.handle(command);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(dictionaryDto.id())
                .toUri();

        return ResponseEntity.created(location).body(dictionaryDto);
    }

    @PostMapping("/courses")
    public ResponseEntity<CourseSummary> createCourse(@RequestBody CourseCreateRequest request){
        val command = new CreateCourseCommand(
                request.title(),
                request.description(),
                request.sourceLanguage(),
                request.targetLanguage(),
                request.dictionaryId()
        );

        CourseSummary courseDto = createCourseHandler.handle(command);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(courseDto.id())
                .toUri();

        return ResponseEntity.created(location).body(courseDto);
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<CourseDetails> getCourse(@PathVariable Long id){
        val command = new GetCourseByIdQuery(id);

        CourseDetails response = getCourseByIdHandler.handle(command);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/lessons")
    public ResponseEntity<LessonSummary> createLesson(@RequestBody LessonCreateRequest request) {
        val command = new CreateLessonCommand(request.number(), request.title());

        LessonSummary lessonDto = createLessonHandler.handle(command);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(lessonDto.id())
                .toUri();

        return ResponseEntity.created(location).body(lessonDto);
    }

    @GetMapping("/lessons/{id}")
    public ResponseEntity<LessonDetails> getLesson(@PathVariable Long id) {
        val command = new GetLessonByIdQuery(id);

        LessonDetails response = getLessonByIdHandler.handle(command);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/words")
    public ResponseEntity<WordDto> createWord(WordCreateRequest request) {
        val command = new CreateWordCommand(
                request.word(),
                request.language(),
                request.languageLevel(),
                request.difficultyScore()
        );

        WordDto wordDto = createWordHandler.handle(command);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(wordDto.id())
                .toUri();

        return ResponseEntity.created(location).body(wordDto);
    }
}
