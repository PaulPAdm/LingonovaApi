package io.github.paulpope.temulang.library.services;

import io.github.paulpope.temulang.library.dto.LessonResponse;
import io.github.paulpope.temulang.library.entities.Book;
import io.github.paulpope.temulang.library.entities.Lesson;
import io.github.paulpope.temulang.library.repositories.BooksRepository;
import io.github.paulpope.temulang.library.repositories.LessonsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {
    private final BooksRepository booksRepository;
    private final LessonsRepository lessonsRepository;

    @Autowired
    public LibraryService(BooksRepository booksRepository, LessonsRepository lessonsRepository) {
        this.booksRepository = booksRepository;
        this.lessonsRepository = lessonsRepository;
    }

    public ResponseEntity<?> getAllLessonsByBookId(int bookId) {
       var book = booksRepository.findById(bookId);
       List<LessonResponse> responses = new ArrayList<>();

       for (Lesson lesson : book.getLessons()) {
           var response = LessonResponse
                   .builder()
                   .setLessonNumber(lesson.getNumber())
                   .setLessonTitle(lesson.getTitle())
                   .build();
           responses.add(response);
       }
       return ResponseEntity.ok(responses);
    }
}
