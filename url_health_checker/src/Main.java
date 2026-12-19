import main.java.org.example.service.UrlHealthCheckService;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> urls = List.of(
                "https://google.com",
                "https://github.com",
                "https://amazon.com",
                "https://stackoverflow.com",
                "https://openai.com"
        );

        List<Thread> threads = new ArrayList<>();

        UrlHealthCheckService service = new UrlHealthCheckService();

        long start = System.nanoTime();

        for (String url: urls) {
            Thread thread = new Thread(() -> {
                service.checkUrl(url);
            });

            threads.add(thread);
        }

        for (Thread thread : threads) {
            thread.start();
        }

        for(Thread thread: threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        long end = System.nanoTime();

        System.out.println("Total time: " + (end - start) / 1_000_000 + " ms");
    }
}