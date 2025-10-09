package io.github.paulpope.lingonova.learningcontent.dto.mappers.courses;

import io.github.paulpope.lingonova.learningcontent.dto.course.CourseSummary;
import io.github.paulpope.lingonova.learningcontent.dto.dictionaries.DictionarySummary;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.lessons.LessonSummaryMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Course;
import io.github.paulpope.lingonova.learningcontent.dto.course.CourseDetails;
import io.github.paulpope.lingonova.learningcontent.entities.Dictionary;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CourseDtoMapper implements CourseDetailsMapper, CourseSummaryMapper {
    private final LessonSummaryMapper lessonDtoMapper;

    @Override
    public CourseDetails toDetails(Course course) {
        Dictionary dictionary = course.getDictionary();
        val dictionarySummary = new DictionarySummary(
                dictionary.getId(),
                dictionary.getFirstLanguage(),
                dictionary.getSecondLanguage(),
                dictionary.getTranslations().size()
                );

        return new CourseDetails(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getSourceLanguage(),
                course.getTargetLanguage(),
                dictionarySummary,
                lessonDtoMapper.fromListToSummaries(course.getLessons())
        );
    }

    @Override
    public CourseSummary toSummary(Course entity) {
        return new CourseSummary(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getSourceLanguage(),
                entity.getTargetLanguage()
        );
    }
}
