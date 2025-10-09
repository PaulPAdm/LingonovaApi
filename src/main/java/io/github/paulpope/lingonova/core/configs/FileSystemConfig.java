package io.github.paulpope.lingonova.core.configs;

import io.github.paulpope.lingonova.core.repositories.MediaFilesRepository;
import io.github.paulpope.lingonova.core.repositories.MediaFilesRepositoryImp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FileSystemConfig {
    @Bean
    public MediaFilesRepository mediaManager() {
        return MediaFilesRepositoryImp
                .builder()
                .baseDirectory(System.getenv().getOrDefault("MEDIA_RESOURCE_DIR", "media_resources"))
                .imageDirectory(System.getenv().getOrDefault("IMAGES_DIR", "images"))
                .videoDirectory(System.getenv().getOrDefault("VIDEOS_DIR", "videos"))
                .build();
    }
}
