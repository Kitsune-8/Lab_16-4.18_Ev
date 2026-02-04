package com.example.messageapp.controller;

import com.example.messageapp.dto.Message;
import com.example.messageapp.dto.Person;
import com.example.messageapp.service.MessageService;
import com.example.messageapp.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    private PersonService personService;

    @Autowired
    private MessageService messageService;

    @GetMapping
    public List<Person> getAllPersons() {
        return personService.getAllPersons();
    }

    @GetMapping("/{id}")
    public Person getPersonById(@PathVariable int id) {
        return personService.getPersonById(id);
    }

    @PostMapping
    public Person addPerson(@RequestBody Person person) {
        return personService.addPerson(person);
    }

    @PutMapping("/{id}")
    public Person updatePerson(@PathVariable int id, @RequestBody Person updatedPerson) {
        return personService.updatePerson(id, updatedPerson);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePerson(@PathVariable int id) {
        personService.deletePerson(id);
        return ResponseEntity.ok("Person with id " + id + " deleted");
    }

    // Вывод списка сообщений пользователя
    @GetMapping("/{personId}/message")
    public List<Message> getPersonMessages(@PathVariable int personId) {
        return messageService.getMessagesByPersonId(personId);
    }

    // Вывод сообщения по id пользователя
    @GetMapping("/{personId}/message/{messageId}")
    public Message getPersonMessage(@PathVariable int personId, @PathVariable int messageId) {
        return messageService.getMessageByPersonIdAndMessageId(personId, messageId);
    }

    // Сообщение пользователю с проверкой
    @PostMapping("/{personId}/message")
    public Message addMessageToPerson(@PathVariable int personId, @RequestBody Message message) {
        return messageService.addMessageToPerson(personId, message);
    }

    // Удаление сообщение у пользователя
    @DeleteMapping("/{personId}/message/{messageId}")
    public ResponseEntity<String> deleteMessageFromPerson(
            @PathVariable int personId, @PathVariable int messageId) {
        messageService.deleteMessageFromPerson(personId, messageId);
        return ResponseEntity.ok("Message with id " + messageId +
                " deleted from person " + personId);
    }
}