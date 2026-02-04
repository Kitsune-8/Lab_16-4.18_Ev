package com.example.messageapp.service;

import com.example.messageapp.dto.Person;
import com.example.messageapp.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    public Person getPersonById(int id) {
        Person person = personRepository.findById(id);
        if (person == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Person with id " + id + " not found");
        }
        return person;
    }

    public Person addPerson(Person person) {
        return personRepository.save(person);
    }

    public Person updatePerson(int id, Person updatedPerson) {
        Person existingPerson = personRepository.findById(id);
        if (existingPerson == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Person with id " + id + " not found");
        }

        existingPerson.setFirstname(updatedPerson.getFirstname());
        existingPerson.setSurname(updatedPerson.getSurname());
        existingPerson.setLastname(updatedPerson.getLastname());
        existingPerson.setBirthday(updatedPerson.getBirthday());

        return personRepository.save(existingPerson);
    }

    public void deletePerson(int id) {
        personRepository.deleteById(id);
    }
}