package main.java.org.example.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.Semaphore;

public class UrlHealthCheckService {
    private final HttpClient client;
    private final Semaphore semaphore;

    public UrlHealthCheckService() {
        this.client = HttpClient.newHttpClient();
        this.semaphore = new Semaphore(2, true);
    }

    public void checkUrl(String url) {
        boolean permitAcquired = false;

        try {
            semaphore.acquire();
            permitAcquired = true;
            Thread currentThread = Thread.currentThread();
            System.out.println("Thread name: " + currentThread.getName());
            System.out.println("Is virtual: " + currentThread.isVirtual());

            long start = System.nanoTime();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(5))
                    .GET()
                    .build();

            HttpResponse<String> res = client.send(request, HttpResponse.BodyHandlers.ofString());

            long end = System.nanoTime();

            boolean isUp = res.statusCode() >= 200 && res.statusCode() < 400;

            System.out.println("URL " + url + " is UP:  " + isUp);
            System.out.println("Status code for url: " + url + " is: " + res.statusCode());
            System.out.println("Time taken: " + (end - start) / 1_000_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Request interrupted: " + url);
        } catch (Exception e) {
            System.out.println("Request failed: " + url + ", reason: " + e.getMessage());
        } finally {
            if(permitAcquired) {
                semaphore.release();
            }
        }
    }
}
