package io.github.paulpope.lingonova.learningcontent.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Query;
import io.github.paulpope.lingonova.learningcontent.dto.course.CourseSummary;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.courses.CourseSummaryMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Course;
import io.github.paulpope.lingonova.learningcontent.repositories.CoursesRepository;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.SearchCoursesQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchCoursesHandler implements Query<SearchCoursesQuery, List<CourseSummary>> {
    private final CoursesRepository coursesRepository;
    private final CourseSummaryMapper mapper;

    @Override
    public List<CourseSummary> handle(SearchCoursesQuery input) {
        List<Course> courses = coursesRepository.findAll();

        return mapper.fromListToSummaries(courses);
    }
}
