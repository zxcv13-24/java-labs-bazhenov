package edu.course.lab03;

import java.util.Objects;

public class TaskPrioritizer {
    private final PriorityPolicy policy;

    public TaskPrioritizer(PriorityPolicy policy) {
        this.policy = Objects.requireNonNull(policy, "policy");
    }

    public ProjectTask chooseMoreImportant(ProjectTask a, ProjectTask b) {
        Objects.requireNonNull(a, "a");
        Objects.requireNonNull(b, "b");
        return policy.calculatePriority(a) >= policy.calculatePriority(b) ? a : b;
    }
}