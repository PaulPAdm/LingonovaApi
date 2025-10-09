package io.github.paulpope.lingonova.editor.usecases.handlers;

import io.github.paulpope.lingonova.core.usecases.commands.Command;
import io.github.paulpope.lingonova.editor.usecases.commands.CreateWordCommand;
import io.github.paulpope.lingonova.learningcontent.dto.WordDto;
import io.github.paulpope.lingonova.learningcontent.dto.mappers.words.WordDetailsMapper;
import io.github.paulpope.lingonova.learningcontent.entities.Word;
import io.github.paulpope.lingonova.learningcontent.exceptions.AlreadyExistException;
import io.github.paulpope.lingonova.learningcontent.repositories.WordsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateWordHandler implements Command<CreateWordCommand, WordDto> {
    private final WordsRepository wordsRepository;
    private final WordDetailsMapper mapper;

    @Override
    public WordDto handle(CreateWordCommand input) {
        if (wordsRepository.existsByWord(input.word())){
            throw new AlreadyExistException("word already exists");
        }

        Word word = new Word(input.word(), input.languageLevel(), input.difficulty(),  input.language());
        return mapper.toDetails(wordsRepository.save(word));
    }
}
