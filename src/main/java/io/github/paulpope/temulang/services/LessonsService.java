package io.github.paulpope.temulang.services;

import io.github.paulpope.temulang.dto.LessonResponse;
import io.github.paulpope.temulang.entities.Lesson;
import io.github.paulpope.temulang.repositories.LessonsRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Service
public class LessonsService {
    private final LessonsRepository lessonsRepository;

    @Autowired
    public LessonsService(LessonsRepository lessonsRepository) {
        this.lessonsRepository = lessonsRepository;
    }

    public List<LessonResponse> getLessonsByBook(@PathVariable int bookId) throws EntityNotFoundException {
       List<Lesson> lessons = lessonsRepository.findByBookId(bookId);

       if(lessons.isEmpty() ){
           throw new EntityNotFoundException("Lesson not found");
       }

       List<LessonResponse> lessonResponses = new ArrayList<>();
       for (Lesson lesson : lessons) {
           var lessonResponse = new LessonResponse();

           lessonResponse.setLessonNumber(lesson.getLessonNumber());
           lessonResponse.setLessonTitle(lesson.getLessonTitle());

           lessonResponses.add(lessonResponse);
       }
       return lessonResponses;
    }
}
