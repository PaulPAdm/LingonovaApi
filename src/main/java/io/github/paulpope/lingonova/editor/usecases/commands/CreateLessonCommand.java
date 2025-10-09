package io.github.paulpope.lingonova.editor.usecases.commands;

public record CreateLessonCommand(
        int number,
        String title,
        Long courseId,
        int iconId
) {
    public CreateLessonCommand(int number, String title) {
        this(number, title, null, 0);
    }
}
