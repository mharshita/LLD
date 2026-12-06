package main.java.org.example.taskScheduler.service;

import main.java.org.example.taskScheduler.enums.ExecutionStatus;
import main.java.org.example.taskScheduler.model.Scheduler;
import main.java.org.example.taskScheduler.model.Task;

import java.time.LocalDateTime;
import java.util.*;

public class TaskExecutorService {
    private static final int MAX_TASKS_EXECUTING = 10;

    private Task[] failedTasks;
    private final List<Task> completedTasks = new ArrayList<>();
    private Task[] cancelledTasks;
    private final PriorityQueue<Task> scheduledTasksQueue;

    private final PriorityQueue<Task> readyTasksQueue = new PriorityQueue<>(Comparator.comparingInt((Task task) -> task.getPriority().getRank()).reversed());

    public TaskExecutorService(PriorityQueue<Task> scheduledTasksQueue) {
        this.scheduledTasksQueue = scheduledTasksQueue;
    }

    public void runTasks() {
        int tasksExecuted = 0;

        while (!readyTasksQueue.isEmpty() &&
                tasksExecuted < MAX_TASKS_EXECUTING) {

            Task task = readyTasksQueue.poll();

            task.markTaskRunning();
            task.displayTask();
            task.markTaskCompleted();

            completedTasks.add(task);

            tasksExecuted++;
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
