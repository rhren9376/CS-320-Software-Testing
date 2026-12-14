package taskservice;

import java.util.HashMap;
import java.util.Map;

public class TaskService {
	private final Map<String, Task> tasks = new HashMap<>();

    // Add a new task with a unique ID.
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }

        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException(
                "Task ID already exists");
        }

        tasks.put(task.getTaskId(), task);
    }

    // Delete a task using its ID.
    public void deleteTask(String taskId) {
        if (tasks.remove(taskId) == null) {
            throw new IllegalArgumentException(
                "Task ID not found");
        }
    }

    // Update the name of an existing task.
    public void updateTaskName(String taskId, String name) {
        Task task = getTask(taskId);
        task.setName(name);
    }

    // Update the description of an existing task.
    public void updateTaskDescription(
            String taskId, String description) {
        Task task = getTask(taskId);
        task.setDescription(description);
    }

    // Retrieve a task using its ID.
    public Task getTask(String taskId) {
        Task task = tasks.get(taskId);

        if (task == null) {
            throw new IllegalArgumentException(
                "Task ID not found");
        }

        return task;
    }
}