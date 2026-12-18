package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StatusPriorityPolicyTest {

    private final PriorityPolicy policy = new StatusPriorityPolicy();

    @Test
    void priorityScalesWithStatus() {
        assertEquals(100, policy.calculatePriority(new ProjectTask("A", 5, 1)));
        assertEquals(300, policy.calculatePriority(new ProjectTask("B", 1, 3)));
    }

    @Test
    void statusDominatesEffort() {
        ProjectTask lowEffortHighStatus  = new ProjectTask("H", 1, 3);
        ProjectTask highEffortLowStatus  = new ProjectTask("L", 100, 1);
        assertTrue(policy.calculatePriority(lowEffortHighStatus)
                > policy.calculatePriority(highEffortLowStatus));
    }
}