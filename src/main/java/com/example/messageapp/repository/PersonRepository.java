package com.example.messageapp.repository;

import com.example.messageapp.dto.Message;
import com.example.messageapp.dto.Person;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class PersonRepository {
    private final List<Person> persons = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public PersonRepository() {
        // Создаем тестовых пользователей
        Person person1 = new Person(idCounter.getAndIncrement(), "Ян", "Сергеевич", "Ушаков", "1990-11-08");
        Person person2 = new Person(idCounter.getAndIncrement(), "Александра", "Петровна", "Василькова", "1997-08-22");

        // Создаем тестовые сообщения для пользователей
        person1.addMessage(new Message(1, "Приветствие", "Добро пожаловать!", LocalDateTime.now().minusDays(2)));
        person1.addMessage(new Message(2, "Встреча", "Не забудьте о встрече", LocalDateTime.now().minusHours(5)));
        person2.addMessage(new Message(3, "Уведомление", "Завтра собрание", LocalDateTime.now().minusDays(1)));

        persons.add(person1);
        persons.add(person2);
    }

    public List<Person> findAll() {
        return new ArrayList<>(persons);
    }

    public Person findById(int id) {
        return persons.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Person save(Person person) {
        if (person.getId() == 0) {
            person.setId(idCounter.getAndIncrement());
            persons.add(person);
        } else {
            for (int i = 0; i < persons.size(); i++) {
                if (persons.get(i).getId() == person.getId()) {
                    persons.set(i, person);
                    break;
                }
            }
        }
        return person;
    }

    public void deleteById(int id) {
        persons.removeIf(p -> p.getId() == id);
    }

    public long count() {
        return persons.size();
    }
}