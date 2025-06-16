package io.github.paulpope.temulang.library.dto;

import io.github.paulpope.temulang.library.entities.Lesson;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class LessonResponse {
    private int lessonNumber;
    private String lessonTitle;
    private List<WordResponse> wordsResponses;

    public static LessonResponse from(Lesson lesson) {
        return new LessonResponse(
                lesson.getNumber(),
                lesson.getTitle(),
                WordResponse.fromWords(lesson.getWords())
        );
    }
}
