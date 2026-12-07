import main.java.org.example.taskScheduler.enums.ExecutionStatus;
import main.java.org.example.taskScheduler.enums.TaskPriority;
import main.java.org.example.taskScheduler.model.Scheduler;
import main.java.org.example.taskScheduler.model.Task;
import main.java.org.example.taskScheduler.service.TaskExecutorService;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Scheduler scheduler = new Scheduler();

        Task task1 = new Task(
                1,
                "first task",
                "This is first task description",
                LocalDateTime.now(),
                TaskPriority.LOW
        );

        Task task2 = new Task(
                2,
                "second task",
                "This is second task description",
                LocalDateTime.now(),
                TaskPriority.HIGH
        );

        Task task3 = new Task(
                3,
                "Third task",
                "This is the third task",
                LocalDateTime.now(),
                TaskPriority.MEDIUM
        );

        Task task4 = new Task(
                4,
                "Fourth task",
                "This is the fourth task",
                LocalDateTime.now(),
                TaskPriority.HIGH
        );


        scheduler.scheduleTask(task1);
        scheduler.scheduleTask(task2);
        scheduler.scheduleTask(task3);
        scheduler.scheduleTask(task4);

        TaskExecutorService service = new TaskExecutorService(scheduler.getScheduledTasksQueue());

        service.execute();

        System.out.println("Completed tasks: " + service.getCompletedTasks().size());

        System.out.println("Failed tasks: " + service.getFailedTasks().size());
    }
}
