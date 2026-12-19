import main.java.org.example.service.UrlHealthCheckService;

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

        UrlHealthCheckService service = new UrlHealthCheckService();

        for (String url: urls) {
            service.checkUrl(url);
        }
    }
}