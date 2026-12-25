package main.java.org.example.whatsapp.model;

import main.java.org.example.whatsapp.enums.MessageStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Chat {
    private final List<User> participants;
    private final List<Message> messages;
    private final Map<User, LocalDateTime> joinedAt = new HashMap<>();

    public Chat(List<User> participants) {
        this.participants = new ArrayList<>(participants);
        this.messages = new ArrayList<>();

        for(User participant: participants) {
            joinedAt.put(participant, LocalDateTime.now());
            participant.addChat(this);
        }
    }

    public void addParticipants(User user) {
        if(!participants.contains(user)) {
            participants.add(user);
            joinedAt.put(user, LocalDateTime.now());
            user.addChat(this);
        }
    }

    public synchronized void sendMessage(String message, User sentBy) {
        if(!participants.contains(sentBy)) {
            throw new IllegalArgumentException();
        }

        Message Newmessage = new Message(message, MessageStatus.PENDING, sentBy, LocalDateTime.now());

        messages.add(Newmessage);

        Newmessage.setStatus(MessageStatus.DELIVERED);
    }

    public void getMessages(User user) {
        LocalDateTime joinTime = joinedAt.get(user);

        for (Message message: messages) {
            if (!message.getSentAt().isBefore(joinTime)) {
                message.getMessage();
            }
        }
    }
}
