package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

public class IssueRegistry {
    private final Map<IssueId, ProjectTask> storage = new HashMap<>();

    public void addOrReplace(IssueId id, ProjectTask task) {
        storage.put(id, task);
    }

    public ProjectTask get(IssueId id) {
        return storage.get(id);
    }

    public ProjectTask remove(IssueId id) {
        return storage.remove(id);
    }

    public boolean contains(IssueId id) {
        return storage.containsKey(id);
    }

    public int size() {
        return storage.size();
    }
}