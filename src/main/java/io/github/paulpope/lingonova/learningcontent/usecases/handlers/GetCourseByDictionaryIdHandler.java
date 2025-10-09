package io.github.paulpope.lingonova.learningcontent.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Query;
import io.github.paulpope.lingonova.learningcontent.dto.course.CourseDetails;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.courses.CourseDetailsMapper;
import io.github.paulpope.lingonova.learningcontent.exceptions.CourseNotFoundException;
import io.github.paulpope.lingonova.learningcontent.repositories.CoursesRepository;
import io.github.paulpope.lingonova.learningcontent.usecases.commands.GetCourseByDictionaryIdQuery;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetCourseByDictionaryIdHandler implements Query<GetCourseByDictionaryIdQuery, CourseDetails> {
    private final CourseDetailsMapper courseMapper;
    private final CoursesRepository coursesRepository;

    @Override
    public CourseDetails handle(GetCourseByDictionaryIdQuery input) {
        val course = coursesRepository.findByDictionaryId(input.dictionaryId()).orElseThrow(CourseNotFoundException::new);

        return courseMapper.toDetails(course);
    }
}
