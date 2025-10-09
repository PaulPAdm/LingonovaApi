package io.github.paulpope.lingonova.learningcontent.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Query;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonSummary;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.lessons.LessonSummaryMapper;
import io.github.paulpope.lingonova.learningcontent.repositories.LessonsRepository;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetLessonsByCourseIdQuery;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetLessonsByCourseIdHandler implements Query<GetLessonsByCourseIdQuery, List<LessonSummary>> {
    private final LessonSummaryMapper lessonMapper;
    private final LessonsRepository lessonsRepository;

    @Override
    public List<LessonSummary> handle(GetLessonsByCourseIdQuery input) {
        val lessons = lessonsRepository.findAllByCourseId(input.courseId());

        return lessonMapper.fromListToSummaries(lessons);
    }
}
