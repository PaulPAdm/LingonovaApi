package io.github.paulpope.temulang.controlers;

import io.github.paulpope.temulang.dto.LessonResponse;
import io.github.paulpope.temulang.services.LessonsService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("api/books/{bookId}/lessons")
public class LessonsController {
    private final LessonsService lessonsService;

    @Autowired
    public LessonsController(LessonsService lessonsService) {
        this.lessonsService = lessonsService;
    }

    @GetMapping
    public List<LessonResponse> getLessonsByBook(@PathVariable int bookId) {
        try {
            return lessonsService.getLessonsByBook(bookId);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
