package com.todo;

import java.util.HashMap;
import java.util.Map;

public class TaskService {

    private Map<Integer, Task> tasks = new HashMap<>();

    // ADD TASK
    public void addTask(Task task) {
        if (tasks.containsKey(task.getId())) {
            throw new RuntimeException("Task already exists!");
        }
        tasks.put(task.getId(), task);
    }

    // GET TASK
    public Task getTask(int id) {
        return tasks.get(id);
    }

    // UPDATE TASK
    public void updateTask(int id, String newTitle) {
        Task task = tasks.get(id);
        if (task == null) {
            throw new RuntimeException("Task not found!");
        }
        task.setTitle(newTitle);
    }

    // DELETE TASK
    public void deleteTask(int id) {
        if (!tasks.containsKey(id)) {
            throw new RuntimeException("Task not found!");
        }
        tasks.remove(id);
    }

    // COUNT TASKS
    public int getTaskCount() {
        return tasks.size();
    }
}