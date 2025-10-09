package io.github.paulpope.lingonova.learningcontent.exceptions;

public class ExerciseNotFoundException extends NotFoundException {
    public ExerciseNotFoundException() {
        super("Exercise not found");
    }
}
