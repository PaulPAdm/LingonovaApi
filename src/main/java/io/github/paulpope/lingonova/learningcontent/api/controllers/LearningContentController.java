package io.github.paulpope.lingonova.learningcontent.api.controllers;

import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonDetails;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonSummary;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetLessonByNumberQuery;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetLessonsByCourseIdQuery;
import io.github.paulpope.lingonova.learningcontent.usecases.handlers.GetLessonByNumberHandler;
import io.github.paulpope.lingonova.learningcontent.usecases.handlers.GetLessonsByCourseIdHandler;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/learning-content")
@RequiredArgsConstructor
public class LearningContentController {
    private final GetLessonsByCourseIdHandler getLessonsByCourseIdHandler;
    private final GetLessonByNumberHandler getLessonByNumberHandler;


    @GetMapping("/courses/{courseId}/lessons")
    public ResponseEntity<List<LessonSummary>> findAllByBookId(@PathVariable long courseId) {
        val command = new GetLessonsByCourseIdQuery(courseId);

        List<LessonSummary> response = getLessonsByCourseIdHandler.handle(command);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/courses/{courseId}/lessons/{lessonNumber}")
    public ResponseEntity<LessonDetails> findLessonByLessonNumber(@PathVariable long courseId, @PathVariable int lessonNumber) {
        val command = new GetLessonByNumberQuery(lessonNumber, courseId);

        LessonDetails response = getLessonByNumberHandler.handle(command);
        return ResponseEntity.ok().body(response);
    }

//    @GetMapping("/lesson/image/{id}")
//    public ResponseEntity<byte[]> findLessonByImageName(@PathVariable int id) {
//        return learningContentService.getLessonImage(id);
//    }
}