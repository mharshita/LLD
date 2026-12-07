package main.java.org.example.taskScheduler.service;

import main.java.org.example.taskScheduler.enums.ExecutionStatus;
import main.java.org.example.taskScheduler.model.Scheduler;
import main.java.org.example.taskScheduler.model.Task;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;

public class TaskExecutorService {
    private static final int MAX_TASKS_EXECUTING = 10;
    private final Semaphore semaphore = new Semaphore(MAX_TASKS_EXECUTING);

    private final Queue<Task> failedTasks = new ConcurrentLinkedQueue<>();
    private final Queue<Task> completedTasks = new ConcurrentLinkedQueue<>();
    private Task[] cancelledTasks;
    private final PriorityBlockingQueue<Task> scheduledTasksQueue;

    private final PriorityBlockingQueue<Task> readyTasksQueue = new PriorityBlockingQueue<>(11, Comparator.comparingInt((Task task) -> task.getPriority().getRank()).reversed().thenComparing(Task::getExecutionTime));

    public TaskExecutorService(PriorityBlockingQueue<Task> scheduledTasksQueue) {
        this.scheduledTasksQueue = scheduledTasksQueue;
    }

    private void runTasks() {
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {

            while (!readyTasksQueue.isEmpty()) {
                Task task = readyTasksQueue.poll();

                if (task == null) {
                    break;
                }

                executor.submit(() -> {
                    boolean permitAcquired = false;

                    try {
                        semaphore.acquire();
                        permitAcquired = true;

                        if (!task.markTaskRunning()) {
                            return;
                        }

                        task.displayTask();

                        if (task.markTaskCompleted()) {
                            completedTasks.add(task);
                        }

                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();

                    } catch (Exception e) {
                        task.markTaskFailed();
                        failedTasks.add(task);
                        System.err.println("Task failed: " + e.getMessage());

                    } finally {
                        if (permitAcquired) {
                            semaphore.release();
                        }
                    }
                });
            }
        }
    }

    public synchronized ExecutionStatus execute() {
        LocalDateTime now = LocalDateTime.now();

        while (!scheduledTasksQueue.isEmpty() && !scheduledTasksQueue.peek().getExecutionTime().isAfter(now)) {
            Task task = scheduledTasksQueue.poll();
            readyTasksQueue.add(task);
        }

        runTasks();

        return ExecutionStatus.SUCCESS;
    }

    public Queue<Task> getCompletedTasks() {
        return completedTasks;
    }

    public Queue<Task> getFailedTasks() {
        return failedTasks;
    }

    public int getReadyTasksCount() {
        return readyTasksQueue.size();
    }

    public int getScheduledTasksCount() {
        return scheduledTasksQueue.size();
    }
}
