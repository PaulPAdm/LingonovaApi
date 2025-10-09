package io.github.paulpope.lingonova.auth.components;

public interface CodeHasher {
    boolean matches(String raw, String hash);
    String encode(String raw);
}
