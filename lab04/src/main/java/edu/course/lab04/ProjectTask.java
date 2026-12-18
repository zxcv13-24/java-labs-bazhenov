package edu.course.lab04;

public class ProjectTask {
    private final String description;

    public ProjectTask(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "ProjectTask{" + "description='" + description + '\'' + '}';
    }
}