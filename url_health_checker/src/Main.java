import main.java.org.example.service.UrlHealthCheckService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        List<String> urls = List.of(
                "https://google.com",
                "https://github.com",
                "https://amazon.com",
                "https://stackoverflow.com",
                "https://openai.com"
        );

        UrlHealthCheckService service = new UrlHealthCheckService();

        long start = System.nanoTime();

        try(ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (String url: urls) {
                executor.submit(() -> {
                    service.checkUrl(url);
                });
            }
        }

        long end = System.nanoTime();

        System.out.println("Total time: " + (end - start) / 1_000_000 + " ms");
    }
}