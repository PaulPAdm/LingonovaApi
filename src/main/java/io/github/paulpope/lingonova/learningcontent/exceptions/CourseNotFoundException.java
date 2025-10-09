package io.github.paulpope.lingonova.learningcontent.exceptions;

public class CourseNotFoundException extends NotFoundException {
    public CourseNotFoundException() {
        super("Course not found");
    }
}
