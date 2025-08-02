package io.github.paulpope.lingonova.library.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class LibraryConfig {
    public static String getImageDir() {
        return System.getenv().getOrDefault("RESOURCE_DIR", "test_resources/");
    }
}
