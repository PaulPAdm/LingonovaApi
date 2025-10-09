package io.github.paulpope.lingonova.learningcontent.exceptions;

public class LessonNotFoundException extends NotFoundException {
    public LessonNotFoundException() {
        super("lesson not found");
    }
}
