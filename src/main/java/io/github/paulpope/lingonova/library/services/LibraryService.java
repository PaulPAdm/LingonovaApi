package io.github.paulpope.lingonova.library.services;

import io.github.paulpope.lingonova.library.config.LibraryConfig;
import io.github.paulpope.lingonova.library.dto.factories.LessonResponseFactory;
import io.github.paulpope.lingonova.library.dto.responses.LessonResponse;
import io.github.paulpope.lingonova.library.entities.Lesson;
import io.github.paulpope.lingonova.library.repositories.LessonsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {
    private final LessonsRepository lessonsRepository;
    private final LessonResponseFactory responseFactory;

    @Autowired
    public LibraryService( LessonsRepository lessonsRepository, LessonResponseFactory lessonResponseFactory) {
        this.lessonsRepository = lessonsRepository;
        this.responseFactory = lessonResponseFactory;
    }

    public List<LessonResponse> getAllLessons() {
       List<LessonResponse> lessonResponses = new ArrayList<>();

       for (Lesson lesson : lessonsRepository.findAll()) {
           var response = responseFactory.from( lesson);
           lessonResponses.add(response);
       }
       return lessonResponses;
    }

    public LessonResponse findLessonByNumber(int lessonNumber) {
        return responseFactory.from(lessonsRepository.findLessonByNumber(lessonNumber));
    }

    public ResponseEntity<byte[]> getLessonImage(String imageName) {
        Path imagePath = Paths.get(LibraryConfig.getImageDir(), imageName); // ← путь внутри контейнера

        if (!Files.exists(imagePath)) {
            return ResponseEntity.notFound().build();
        }

        try {
            byte[] bytes = Files.readAllBytes(imagePath);
            String contentType = Files.probeContentType(imagePath);
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .body(bytes);
        }catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
