package com.example.messageapp.repository;

import com.example.messageapp.dto.Message;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class MessageRepository {
    private final List<Message> messages = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(4);
    public MessageRepository() {
    }

    public List<Message> findAll() {
        return new ArrayList<>(messages);
    }

    public Message findById(int id) {
        return messages.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Message save(Message message) {
        if (message.getId() == 0) {
            message.setId(idCounter.getAndIncrement());
            messages.add(message);
        } else {
            for (int i = 0; i < messages.size(); i++) {
                if (messages.get(i).getId() == message.getId()) {
                    messages.set(i, message);
                    break;
                }
            }
        }
        return message;
    }

    public void deleteById(int id) {
        messages.removeIf(m -> m.getId() == id);
    }

    public long count() {
        return messages.size();
    }
}