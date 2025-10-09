package io.github.paulpope.lingonova.learningcontent.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Query;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.courses.CourseDetailsMapper;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetCourseByIdQuery;
import io.github.paulpope.lingonova.learningcontent.dto.course.CourseDetails;
import io.github.paulpope.lingonova.learningcontent.exceptions.CourseNotFoundException;
import io.github.paulpope.lingonova.learningcontent.repositories.CoursesRepository;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetCourseByIdHandler implements Query<GetCourseByIdQuery, CourseDetails> {
    private final CoursesRepository coursesRepository;
    private final CourseDetailsMapper courseMapper;

    @Override
    public CourseDetails handle(GetCourseByIdQuery input) {
        val course = coursesRepository.findById(input.id()).orElseThrow(CourseNotFoundException::new);

        return courseMapper.toDetails(course);
    }
}
