package main.java.org.example.whatsapp.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final int id;
    private final String name;
    private List<Chat> chats;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.chats = new ArrayList<>();
    }

    public String getUserName() {
        return name;
    }

    public void getUser() {
        System.out.println("Id: " + id + " Name: " + name);
    }

    public List<Chat> getChats() {
        return chats;
    }

    public void addChat(Chat chat) {
        if (!chats.contains(chat)) {
            chats.add(chat);
        }
    }
}
