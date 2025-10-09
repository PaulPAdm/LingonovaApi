package io.github.paulpope.lingonova.editor.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Command;
import io.github.paulpope.lingonova.editor.usecases.commands.CreateLessonCommand;
import io.github.paulpope.lingonova.learningcontent.dto.lesson.LessonSummary;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.lessons.LessonSummaryMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Lesson;
import io.github.paulpope.lingonova.learningcontent.exceptions.CourseNotFoundException;
import io.github.paulpope.lingonova.learningcontent.repositories.CoursesRepository;
import io.github.paulpope.lingonova.learningcontent.repositories.LessonsRepository;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CreateLessonHandler implements Command<CreateLessonCommand, LessonSummary> {
    private final LessonsRepository lessonsRepository;
    private final CoursesRepository coursesRepository;
    private final LessonSummaryMapper mapper;

    @Override
    public LessonSummary handle(CreateLessonCommand input) {
        val lesson = new Lesson();
        lesson.setNumber(input.number());
        lesson.setTitle(input.title());
        lesson.setIconId(input.iconId());

        if (input.courseId() != null) {
            val course = coursesRepository.findById(input.courseId()).orElseThrow(CourseNotFoundException::new);
            lesson.setCourse(course);
        }

        return mapper.toSummary(lessonsRepository.save(lesson));
    }
}
