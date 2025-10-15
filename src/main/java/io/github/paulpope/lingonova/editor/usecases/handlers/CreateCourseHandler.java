package io.github.paulpope.lingonova.editor.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Command;
import io.github.paulpope.lingonova.editor.usecases.commands.CreateCourseCommand;
import io.github.paulpope.lingonova.learningcontent.dto.course.CourseSummary;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.courses.CourseSummaryMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Course;
import io.github.paulpope.lingonova.learningcontent.entities.Dictionary;
import io.github.paulpope.lingonova.learningcontent.repositories.CoursesRepository;
import io.github.paulpope.lingonova.learningcontent.repositories.DictionaryRepository;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCourseHandler implements Command<CreateCourseCommand, CourseSummary> {
    private final CoursesRepository coursesRepository;
    private final DictionaryRepository  dictionaryRepository;
    private final CourseSummaryMapper mapper;

    @Override
    public CourseSummary handle(CreateCourseCommand input) {
        Dictionary dictionary;

        if (input.dictionaryId() != null) {
            dictionary = dictionaryRepository.findById(
                            input.dictionaryId())
                    .orElse(new Dictionary(input.sourceLanguage(), input.targetLanguage())
                    );
        }else {
            dictionary = new Dictionary(input.sourceLanguage(), input.targetLanguage());
        }
        val course = new Course(input.title(), input.description(), input.sourceLanguage(), input.targetLanguage(), dictionary);

        return mapper.toSummary(coursesRepository.save(course));
    }
}