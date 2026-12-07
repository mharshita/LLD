package main.java.org.example.taskScheduler.service;

import main.java.org.example.taskScheduler.enums.ExecutionStatus;
import main.java.org.example.taskScheduler.model.Scheduler;
import main.java.org.example.taskScheduler.model.Task;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.*;

public class TaskExecutorService {
    private static final int MAX_TASKS_EXECUTING = 10;

    private final Queue<Task> failedTasks = new ConcurrentLinkedDeque<>();
    private final Queue<Task> completedTasks = new ConcurrentLinkedDeque<>();
    private Task[] cancelledTasks;
    private final PriorityBlockingQueue<Task> scheduledTasksQueue;

    private final PriorityBlockingQueue<Task> readyTasksQueue = new PriorityBlockingQueue<>(11, Comparator.comparingInt((Task task) -> task.getPriority().getRank()).reversed().thenComparing(Task::getExecutionTime));

    public TaskExecutorService(PriorityBlockingQueue<Task> scheduledTasksQueue) {
        this.scheduledTasksQueue = scheduledTasksQueue;
    }

    public void runTasks() {
        try(ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<?>> futures = new ArrayList<>();

            int tasksSubmitted = 0;

            while(!readyTasksQueue.isEmpty() && tasksSubmitted < MAX_TASKS_EXECUTING) {
                Task task = readyTasksQueue.poll();

                Future<?> future = executor.submit(() -> {
                    try {
                        task.markTaskRunning();

                        task.displayTask();

                        task.markTaskCompleted();

                        completedTasks.add(task);
                    } catch (Exception e) {
                        task.markTaskFailed();
                        failedTasks.add(task);
                    }
                });

                futures.add(future);
                tasksSubmitted++;
            }

            for (Future<?> future: futures) {
                try {
                    future.get();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                } catch (ExecutionException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void execute() {
        LocalDateTime now = LocalDateTime.now();

        while (!scheduledTasksQueue.isEmpty() && !scheduledTasksQueue.peek().getExecutionTime().isAfter(now)) {
            Task task = scheduledTasksQueue.poll();
            readyTasksQueue.add(task);
        }

        runTasks();
    }
}
