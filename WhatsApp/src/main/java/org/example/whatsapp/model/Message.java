package main.java.org.example.whatsapp.model;

import main.java.org.example.whatsapp.enums.MessageStatus;

import java.time.LocalDateTime;

public class Message {
    private final String message;
    private MessageStatus status;
    private final User sentBy;
    private final LocalDateTime sentAt;

    public Message(String message, MessageStatus status, User sentBy, LocalDateTime sentAt) {
        this.message = message;
        this.status = status;
        this.sentBy = sentBy;
        this.sentAt = sentAt;
    }

    public void getMessage() {
        System.out.println("Message: " + message);
        System.out.println("Status: " + status);
        System.out.println("Sent by " + sentBy.getUserName() + " at " + sentAt);
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setStatus(MessageStatus newStatus) {
        status = newStatus;
    }
}
