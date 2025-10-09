package io.github.paulpope.lingonova.core.repositories;

import java.util.Optional;

public interface MediaFilesRepository {
    int uploadImage(byte[] image);

    boolean isImageExistById(int id);

    Optional<byte[]> getImageById(int id);
}
