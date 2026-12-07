package main.java.org.example.taskScheduler.model;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.PriorityBlockingQueue;

public class Scheduler {
    private final PriorityBlockingQueue<Task> scheduledTasksQueue = new PriorityBlockingQueue<>(11, Comparator.comparing(Task::getExecutionTime));

    public PriorityBlockingQueue<Task> getScheduledTasksQueue() {
        return scheduledTasksQueue;
    }

    public void scheduleTask(Task task) {
        scheduledTasksQueue.add(task);
        task.markTaskScheduled();
    }
}
