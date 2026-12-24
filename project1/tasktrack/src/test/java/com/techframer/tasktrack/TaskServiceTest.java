package com.techframer.tasktrack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the rules of the to-do list.
 */
public class TaskServiceTest {

    @Test
    public void startsEmpty() {
        TaskService service = new TaskService(new ArrayList<>());

        assertTrue(service.list().isEmpty());
    }

    @Test
    public void addsTask() {
        TaskService service = new TaskService(new ArrayList<>());

        Task task = service.add("Buy bread");

        assertEquals(1, task.getId());
        assertEquals("Buy bread", task.getTitle());
        assertFalse(task.isDone());
        assertEquals(1, service.list().size());
    }

    @Test
    public void marksTaskDone() {
        TaskService service = new TaskService(new ArrayList<>());
        service.add("Buy bread");

        Task task = service.done(1);

        assertTrue(task.isDone());
    }

    @Test
    public void unknownIdGivesNull() {
        TaskService service = new TaskService(new ArrayList<>());

        assertNull(service.done(7));
    }
}
