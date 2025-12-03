package com.example.demospringboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Person;
import com.example.demospringboot.repository.PersonRepository;
import java.util.List;

@Service
public class PersonService {
    
    @Autowired
    private PersonRepository personRepository;

    public List<Person> getAllPerson() {
        return personRepository.findAll();
    }

    public Person addPerson(Person obj) {
        return personRepository.save(obj);
    }

    public Person getPersonById(Integer id) {
        return personRepository.findById(id).orElse(null);
    }

    public Person updatePerson(Integer id, Person obj) {
        obj.setId(id);
        return personRepository.save(obj);
    }
    
    public void deletePerson(Integer id) {
        personRepository.deleteById(id);
    }
}

