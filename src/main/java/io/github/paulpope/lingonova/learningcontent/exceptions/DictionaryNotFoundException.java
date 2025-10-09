package io.github.paulpope.lingonova.learningcontent.exceptions;

public class DictionaryNotFoundException extends NotFoundException {
    public DictionaryNotFoundException() {
        super("Dictionary not found");
    }
}
