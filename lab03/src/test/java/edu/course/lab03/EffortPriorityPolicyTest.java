package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EffortPriorityPolicyTest {

    private final PriorityPolicy policy = new EffortPriorityPolicy();

    @Test
    void priorityEqualsEffort() {
        ProjectTask task = new ProjectTask("A", 7, 1);
        assertEquals(7, policy.calculatePriority(task));
    }

    @Test
    void higherEffortHasHigherPriority() {
        ProjectTask small = new ProjectTask("S", 1, 3);
        ProjectTask big   = new ProjectTask("B", 10, 1);
        assertTrue(policy.calculatePriority(big) > policy.calculatePriority(small));
    }
}