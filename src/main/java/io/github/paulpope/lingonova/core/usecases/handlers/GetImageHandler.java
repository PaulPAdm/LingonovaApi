package io.github.paulpope.lingonova.core.usecases.handlers;

import io.github.paulpope.lingonova.core.exceptions.ImageNotFoundException;
import io.github.paulpope.lingonova.core.repositories.MediaFilesRepository;
import io.github.paulpope.lingonova.core.usecases.commands.GetImageQuery;
import io.github.paulpope.lingonova.core.usecases.commands.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetImageHandler implements Query<GetImageQuery, byte[]> {
    private final MediaFilesRepository mediaFilesRepository;

    @Override
    public byte[] handle(GetImageQuery input) {
       return mediaFilesRepository.getImageById(input.imageId()).orElseThrow(ImageNotFoundException::new);
    }
}
