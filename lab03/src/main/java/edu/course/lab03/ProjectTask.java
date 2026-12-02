package edu.course.lab03;

import java.util.Objects;

public final class ProjectTask {
    private final String title;
    private final int effort;   // трудоёмкость, > 0
    private final int status;   // 1 = низкий, 2 = средний, 3 = высокий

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

    public String getTitle() { return title; }
    public int getEffort()   { return effort; }
    public int getStatus()   { return status; }
}