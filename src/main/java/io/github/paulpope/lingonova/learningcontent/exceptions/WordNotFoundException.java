package io.github.paulpope.lingonova.learningcontent.exceptions;

public class WordNotFoundException extends NotFoundException {
    public WordNotFoundException() {
        super("word not found");
    }
}
