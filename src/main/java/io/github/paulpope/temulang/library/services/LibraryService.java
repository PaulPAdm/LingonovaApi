package io.github.paulpope.temulang.library.services;

import io.github.paulpope.temulang.library.dto.LessonResponse;
import io.github.paulpope.temulang.library.entities.Lesson;
import io.github.paulpope.temulang.library.repositories.LessonsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {
    private final LessonsRepository lessonsRepository;

    @Autowired
    public LibraryService( LessonsRepository lessonsRepository) {
        this.lessonsRepository = lessonsRepository;
    }

    public List<LessonResponse> getAllLessons() {
       List<LessonResponse> lessonResponses = new ArrayList<>();

       for (Lesson lesson : lessonsRepository.findAll()) {
           var response = LessonResponse.from( lesson);
           lessonResponses.add(response);
       }
       return lessonResponses;
    }
}
