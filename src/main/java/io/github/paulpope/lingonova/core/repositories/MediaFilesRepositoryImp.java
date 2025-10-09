package io.github.paulpope.lingonova.core.repositories;

import lombok.Builder;
import lombok.val;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Optional;


@Builder
public class MediaFilesRepositoryImp implements MediaFilesRepository {
    private final Path baseDirectory;
    private final Path imageDirectory;
    private final Path videoDirectory;

    private int lastId = 0;


    @Override
    public int uploadImage(byte[] image) {
        try {
            Files.createDirectories(imageDirectory);
            val fileName = String.format("image_%s.jpg", lastId);
            val filePath = imageDirectory.resolve(fileName);
            Files.write(filePath, image,  StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            return lastId++;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean isImageExistById(int id) {
        val fileName = String.format("image_%s.jpg", id);
        val filePath = imageDirectory.resolve(fileName);
        return Files.exists(filePath);
    }

    @Override
    public Optional<byte[]> getImageById(int id) {
        val fileName = String.format("image_%s.jpg", id);
        val filePath = imageDirectory.resolve(fileName);

        try {
            return Optional.of(Files.readAllBytes(filePath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static class MediaFilesRepositoryImpBuilder {
        public MediaFilesRepositoryImpBuilder baseDirectory(String baseDirectory) {
            this.baseDirectory = Path.of(baseDirectory);
            return this;
        }

        public MediaFilesRepositoryImpBuilder imageDirectory(String imageDirectory) {
            this.imageDirectory = this.baseDirectory.resolve(imageDirectory);
            return this;
        }

        public MediaFilesRepositoryImpBuilder videoDirectory(String videoDirectory) {
            this.videoDirectory = this.baseDirectory.resolve(videoDirectory);
            return this;
        }
    }
}
