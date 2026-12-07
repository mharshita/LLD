package main.java.org.example.taskScheduler.model;

import main.java.org.example.taskScheduler.enums.TaskPriority;
import main.java.org.example.taskScheduler.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicReference;

public class Task {
    private final int id;
    private final String name;
    private final String description;
    private final AtomicReference<TaskStatus> status;
    private final TaskPriority priority;
    private final LocalDateTime executionTime;

    public Task(int id, String name, String description, LocalDateTime executionTime, TaskPriority priority) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = new AtomicReference<>(TaskStatus.CREATED);
        this.executionTime = executionTime;
        this.priority = priority;
    }

    public void displayTask() {
        System.out.println("Task Id: " + id);
        System.out.println("Priority: " + priority);
        System.out.println("Name: " + name);
        System.out.println(description);

        System.out.println("Thread: " + Thread.currentThread());
        System.out.println("Is Virtual: " + Thread.currentThread().isVirtual());
    }

    public LocalDateTime getExecutionTime() {
        return executionTime;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public TaskStatus getStatus() {
        return status.get();
    }

    public boolean markTaskScheduled() {
        return status.compareAndSet(
                TaskStatus.CREATED,
                TaskStatus.SCHEDULED
        );
    }

    public boolean markTaskRunning() {
        return status.compareAndSet(
                TaskStatus.SCHEDULED,
                TaskStatus.RUNNING
        );
    }

    public boolean markTaskCompleted() {
        return status.compareAndSet(
                TaskStatus.RUNNING,
                TaskStatus.COMPLETED
        );
    }

    public boolean markTaskFailed() {
        return status.compareAndSet(
                TaskStatus.RUNNING,
                TaskStatus.FAILED
        );
    }

    public boolean markTaskCancelled() {
        return status.compareAndSet(
                TaskStatus.SCHEDULED,
                TaskStatus.CANCELLED
        );
    }
}
