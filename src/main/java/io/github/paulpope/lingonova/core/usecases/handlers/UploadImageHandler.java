package io.github.paulpope.lingonova.core.usecases.handlers;

import io.github.paulpope.lingonova.core.repositories.MediaFilesRepository;
import io.github.paulpope.lingonova.core.usecases.commands.Command;
import io.github.paulpope.lingonova.core.usecases.commands.UploadImageCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UploadImageHandler implements Command<UploadImageCommand, Integer> {
    private final MediaFilesRepository mediaFilesRepository;

    @Override
    public Integer handle(UploadImageCommand input) {
        return mediaFilesRepository.uploadImage(input.image());
    }
}
