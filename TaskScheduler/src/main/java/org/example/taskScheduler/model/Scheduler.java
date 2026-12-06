package main.java.org.example.taskScheduler.model;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;

public class Scheduler {
    private final PriorityQueue<Task> scheduledTasksQueue = new PriorityQueue<>(Comparator.comparing(Task::getExecutionTime));

    public PriorityQueue<Task> getScheduledTasksQueue() {
        return scheduledTasksQueue;
    }

    public void scheduleTask(Task task) {
        scheduledTasksQueue.add(task);
        task.markTaskScheduled();
    }
}
