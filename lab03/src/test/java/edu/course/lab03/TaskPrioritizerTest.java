package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskPrioritizerTest {

    @Test
    void effortPolicyPicksMoreEffortfulTask() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());
        ProjectTask a = new ProjectTask("A", 3, 3);
        ProjectTask b = new ProjectTask("B", 8, 1);
        assertSame(b, prioritizer.chooseMoreImportant(a, b));
    }

    @Test
    void statusPolicyPicksHigherStatusTask() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy());
        ProjectTask a = new ProjectTask("A", 3, 3);
        ProjectTask b = new ProjectTask("B", 8, 1);
        assertSame(a, prioritizer.chooseMoreImportant(a, b));
    }

    @Test
    void policyIsReplaceableWithoutChangingClient() {
        ProjectTask a = new ProjectTask("A", 3, 3);
        ProjectTask b = new ProjectTask("B", 8, 1);

        TaskPrioritizer byEffort = new TaskPrioritizer(new EffortPriorityPolicy());
        TaskPrioritizer byStatus = new TaskPrioritizer(new StatusPriorityPolicy());

        assertSame(b, byEffort.chooseMoreImportant(a, b));
        assertSame(a, byStatus.chooseMoreImportant(a, b));
    }

    @Test
    void inputTasksAreNotMutated() {
        ProjectTask a = new ProjectTask("A", 3, 3);
        ProjectTask b = new ProjectTask("B", 8, 1);
        new TaskPrioritizer(new EffortPriorityPolicy()).chooseMoreImportant(a, b);
        assertEquals("A", a.getTitle());
        assertEquals(3, a.getEffort());
        assertEquals(3, a.getStatus());
        assertEquals("B", b.getTitle());
        assertEquals(8, b.getEffort());
        assertEquals(1, b.getStatus());
    }
}