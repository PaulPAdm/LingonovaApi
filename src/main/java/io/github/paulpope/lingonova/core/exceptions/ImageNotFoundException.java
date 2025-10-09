package io.github.paulpope.lingonova.core.exceptions;

import io.github.paulpope.lingonova.learningcontent.exceptions.NotFoundException;

public class ImageNotFoundException extends NotFoundException {
    public ImageNotFoundException() {
        super("Image doesn't exist");
    }
}
