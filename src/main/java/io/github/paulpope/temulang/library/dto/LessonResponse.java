package io.github.paulpope.temulang.library.dto;

import io.github.paulpope.temulang.library.entities.Lesson;

public class LessonResponse {
    private int lessonNumber;
    private String lessonTitle;

    public static LessonResponseBuilder builder() {
        return new LessonResponseBuilder();
    }

    private LessonResponse() {}

    public int getLessonNumber() {
        return lessonNumber;
    }

    public void setLessonNumber(int lessonNumber) {
        this.lessonNumber = lessonNumber;
    }

    public String getLessonTitle() {
        return lessonTitle;
    }

    public void setLessonTitle(String lessonTitle) {
        this.lessonTitle = lessonTitle;
    }

    public static class LessonResponseBuilder {
        private int lessonNumber;
        private String lessonTitle;

        public LessonResponseBuilder setLessonNumber(int lessonNumber) {
            this.lessonNumber = lessonNumber;
            return this;
        }

        public LessonResponseBuilder setLessonTitle(String lessonTitle) {
            this.lessonTitle = lessonTitle;
            return this;
        }

        public LessonResponse build() {
            var response = new LessonResponse();
            response.setLessonNumber(lessonNumber);
            response.setLessonTitle(lessonTitle);
            return response;
        }
    }
}
