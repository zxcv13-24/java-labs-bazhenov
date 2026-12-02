package edu.course.lab03;

import java.util.Objects;

// Убрали 'final' у класса, теперь от него можно наследоваться
public class ProjectTask {
    // Поля оставляем 'private final', чтобы сохранить неизменяемость после создания
    private final String title;
    private final int effort;
    private final int status;

    public ProjectTask(String title, int effort, int status) {
        if (effort <= 0) {
            throw new IllegalArgumentException("effort must be > 0");
        }
        if (status < 1 || status > 3) {
            throw new IllegalArgumentException("status must be in [1, 3]");
        }
        this.title = Objects.requireNonNull(title, "title");
        this.effort = effort;
        this.status = status;
    }

    // Геттеры
    public String getTitle() { return title; }
    public int getEffort()   { return effort; }
    public int getStatus()   { return status; }
}