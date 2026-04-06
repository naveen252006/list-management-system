package com.todo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {

    TaskService service = new TaskService();

    @Test
    public void testAddTask() {
        Task task = new Task(1, "Study");
        service.addTask(task);
        assertEquals(1, service.getTaskCount());
    }

    @Test
    public void testUpdateTask() {
        Task task = new Task(2, "Read");
        service.addTask(task);

        service.updateTask(2, "Read Book");
        assertEquals("Read Book", service.getTask(2).getTitle());
    }

    @Test
    public void testDeleteTask() {
        Task task = new Task(3, "Write");
        service.addTask(task);

        service.deleteTask(3);
        assertEquals(0, service.getTaskCount());
    }

    @Test
    public void testTaskNotFound() {
        Exception exception = assertThrows(RuntimeException.class, () -> {
            service.deleteTask(100);
        });

        assertEquals("Task not found!", exception.getMessage());
    }
}