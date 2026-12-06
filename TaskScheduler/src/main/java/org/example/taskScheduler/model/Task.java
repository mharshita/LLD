package main.java.org.example.taskScheduler.model;

import main.java.org.example.taskScheduler.enums.TaskPriority;
import main.java.org.example.taskScheduler.enums.TaskStatus;

import java.time.LocalDateTime;

public class Task {
    private final int id;
    private final String name;
    private final String description;
    private TaskStatus status;
    private final TaskPriority priority;
    private final LocalDateTime executionTime;

    public Task(int id, String name, String description, LocalDateTime executionTime, TaskPriority priority) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = TaskStatus.CREATED;
        this.executionTime = executionTime;
        this.priority = priority;
    }

    public void displayTask() {
        System.out.println("Task Id: " + id);
        System.out.println("Priority: " + priority);
        System.out.println("Name: " + name);
        System.out.println(description);
    }

    public LocalDateTime getExecutionTime() {
        return executionTime;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void markTaskCancelled() {
        this.status = TaskStatus.CANCELLED;
        System.out.println("Task: " + id + " " + status);
    }

    public void markTaskFailed() {
        this.status = TaskStatus.FAILED;
        System.out.println("Task: " + id + " " + status);
    }

    public void markTaskCompleted() {
        this.status = TaskStatus.COMPLETED;
        System.out.println("Task: " + id + " " + status);
    }

    public void markTaskScheduled() {
        this.status = TaskStatus.SCHEDULED;
        System.out.println("Task: " + id + " " + status);
    }

    public void markTaskRunning() {
        this.status = TaskStatus.RUNNING;
        System.out.println("Task: " + id + " " + status);
    }
}
