import main.java.org.example.whatsapp.model.Chat;
import main.java.org.example.whatsapp.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        User user1 = new User(1, "user1");
        User user2 = new User(2, "user2");
        User user3 = new User(3, "user3");
        User user4 = new User(4, "user4");

        List<User> participants1 = new ArrayList<>();
        participants1.add(user1);
        participants1.add(user2);

        List<User> participants2 = new ArrayList<>();
        participants2.add(user1);
        participants2.add(user4);

        Chat chat1 = new Chat(participants1);
        Chat chat2 = new Chat(participants2);

        try(ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            executor.submit(() -> {
                chat1.sendMessage("m1 by u1", user1);
                chat1.sendMessage("m2 by u1", user1);
                chat1.sendMessage("m1 by u2", user2);

                chat2.sendMessage("m1 by u4", user4);
                chat2.sendMessage("m2 by u4", user4);
                chat2.sendMessage("m3 by u1", user1);

                chat2.sendMessage("m1 by u3", user3);
            });
        }

        chat2.addParticipants(user3);

        try(ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            executor.submit(() -> {
                chat2.sendMessage("m1 by u3", user3);
                chat2.sendMessage("m3 by u4", user4);
                chat2.sendMessage("m4 by u1", user1);
            });
        }

        List<Chat> user1Chat = user1.getChats();
        List<Chat> user2Chat = user2.getChats();
        List<Chat> user3Chat = user3.getChats();
        List<Chat> user4Chat = user4.getChats();

        user1.getUser();
        for (Chat chat: user1Chat) {
            chat.getMessages(user1);
        }

        System.out.println("=====================================");

        user2.getUser();
        for (Chat chat: user2Chat) {
            chat.getMessages(user2);
        }

        System.out.println("=====================================");

        user3.getUser();
        for (Chat chat: user3Chat) {
            chat.getMessages(user3);
        }

        System.out.println("=====================================");

        user4.getUser();
        for (Chat chat: user4Chat) {
            chat.getMessages(user4);
        }
    }
}