package com.example.messageapp.service;

import com.example.messageapp.dto.Message;
import com.example.messageapp.dto.Person;
import com.example.messageapp.repository.MessageRepository;
import com.example.messageapp.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private PersonRepository personRepository;

    // Все сообщения
    public List<Message> getAllMessages() {
        List<Message> allMessages = new ArrayList<>();

        // Сборка сообщения от всех пользователей
        List<Person> persons = personRepository.findAll();
        for (Person person : persons) {
            allMessages.addAll(person.getMessages());
        }

        // Добавление сообщения из MessageRepository
        allMessages.addAll(messageRepository.findAll());

        return allMessages;
    }

    // Сообщение по ID
    public Message getMessageById(int id) {
        Message message = messageRepository.findById(id);
        if (message == null) {
            // Поиск у пользователей
            List<Person> persons = personRepository.findAll();
            for (Person person : persons) {
                Message msg = person.findMessageById(id);
                if (msg != null) {
                    return msg;
                }
            }
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Message not found");
        }
        return message;
    }

    // Добавить сообщение
    public Message addMessage(Message message) {
        // Проверка в addMessageToPerson
        if (message.getTime() == null) {
            message.setTime(LocalDateTime.now());
        }
        return messageRepository.save(message);
    }

    // Обновление сообщения
    public Message updateMessage(int id, Message updatedMessage) {
        Message existingMessage = getMessageById(id);

        existingMessage.setTitle(updatedMessage.getTitle());
        existingMessage.setText(updatedMessage.getText());
        if (updatedMessage.getTime() != null) {
            existingMessage.setTime(updatedMessage.getTime());
        }

        return messageRepository.save(existingMessage);
    }

    // Удаление сообщения
    public void deleteMessage(int id) {
        messageRepository.deleteById(id);

        // Удаление у всех пользователей
        List<Person> persons = personRepository.findAll();
        for (Person person : persons) {
            person.removeMessage(id);
        }
    }

    // Список сообщений пользователя
    public List<Message> getMessagesByPersonId(int personId) {
        Person person = personRepository.findById(personId);
        if (person == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Person with id " + personId + " not found");
        }
        return person.getMessages();
    }

    // Конкретное сообщение пользователя
    public Message getMessageByPersonIdAndMessageId(int personId, int messageId) {
        Person person = personRepository.findById(personId);
        if (person == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Person with id " + personId + " not found");
        }

        Message message = person.findMessageById(messageId);
        if (message == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Message with id " + messageId + " not found for person " + personId);
        }

        return message;
    }

    // Добавление сообщение пользователю
    public Message addMessageToPerson(int personId, Message message) {
        Person person = personRepository.findById(personId);
        if (person == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Person with id " + personId + " not found");
        }

        if (message.getTime() == null) {
            message.setTime(LocalDateTime.now());
        }

        Message savedMessage = messageRepository.save(message);
        person.addMessage(savedMessage);

        return savedMessage;
    }

    // Удаление сообщение у пользователя
    public void deleteMessageFromPerson(int personId, int messageId) {
        Person person = personRepository.findById(personId);
        if (person == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Person with id " + personId + " not found");
        }

        Message message = person.findMessageById(messageId);
        if (message == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Message with id " + messageId + " not found for person " + personId);
        }

        person.removeMessage(messageId);
        messageRepository.deleteById(messageId);
    }
}