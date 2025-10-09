package io.github.paulpope.lingonova.learningcontent.dto.mappers.lessons;

import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonDetails;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonSummary;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.exercises.ExerciseSummaryMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Lesson;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LessonDtoMapper implements LessonDetailsMapper, LessonSummaryMapper {
    private final ExerciseSummaryMapper exerciseDtoMapper;

    @Override
    public LessonDetails toDetails(Lesson lesson) {
        return new LessonDetails(
                lesson.getId(),
                lesson.getNumber(),
                lesson.getTitle(),
                lesson.getIconId(),
                exerciseDtoMapper.fromListToSummaries(lesson.getExercises())
        );
    }

    @Override
    public LessonSummary toSummary(Lesson lesson) {
        return new LessonSummary(
                lesson.getId(),
                lesson.getNumber(),
                lesson.getTitle()
        );
    }
}
