package io.github.paulpope.lingonova.learningcontent.api.controllers;

import io.github.paulpope.lingonova.learningcontent.dto.course.CourseSummary;
import io.github.paulpope.lingonova.learningcontent.dto.exercises.ExerciseDto;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonDetails;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonSummary;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetExerciseByIdQuery;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetLessonByNumberQuery;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.SearchCoursesQuery;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.SearchLessonsQuery;
import io.github.paulpope.lingonova.learningcontent.usecases.handlers.GetExerciseByIdHandler;
import io.github.paulpope.lingonova.learningcontent.usecases.handlers.GetLessonByNumberHandler;
import io.github.paulpope.lingonova.learningcontent.usecases.handlers.SearchCoursesHandler;
import io.github.paulpope.lingonova.learningcontent.usecases.handlers.SearchLessonsHandler;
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
    private final SearchLessonsHandler searchLessonsHandler;
    private final GetLessonByNumberHandler getLessonByNumberHandler;
    private final SearchCoursesHandler searchCoursesHandler;
    private final GetExerciseByIdHandler getExerciseByIdHandler;


    @GetMapping("/courses")
    public ResponseEntity<List<CourseSummary>> getCourses() {
        val command = new SearchCoursesQuery();

        List<CourseSummary> response = searchCoursesHandler.handle(command);
        return  ResponseEntity.ok(response);
    }

    @GetMapping("/courses/{courseId}/lessons")
    public ResponseEntity<List<LessonSummary>> findAllByBookId(@PathVariable long courseId) {
        val command = new SearchLessonsQuery(courseId);

        List<LessonSummary> response = searchLessonsHandler.handle(command);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/courses/{courseId}/lessons/{lessonNumber}")
    public ResponseEntity<LessonDetails> findLessonByLessonNumber(@PathVariable long courseId, @PathVariable int lessonNumber) {
        val command = new GetLessonByNumberQuery(lessonNumber, courseId);

        LessonDetails response = getLessonByNumberHandler.handle(command);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/exercises/{id}")
    public ResponseEntity<ExerciseDto> getExercisesByExerciseNumber(@PathVariable long id) {
        val command = new GetExerciseByIdQuery(id);

        ExerciseDto response = getExerciseByIdHandler.handle(command);
        return ResponseEntity.ok(response);
    }
}