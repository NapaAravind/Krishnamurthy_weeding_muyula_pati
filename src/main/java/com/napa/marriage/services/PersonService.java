package com.napa.marriage.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.napa.marriage.entities.Person;
import com.napa.marriage.repositories.PersonRepository;

@Service
public class PersonService {

	@Autowired
    private PersonRepository repository;

    public List<Person> getAllPersons() {
        return repository.findAll();
    }

    public Person getPersonById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Person savePerson(Person person) {
        return repository.save(person);
    }

    public Person updatePerson(Long id, Person person) {
        Person existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(person.getName());
            existing.setVillageName(person.getVillageName());
            existing.setAmount(person.getAmount());
            existing.setPaymentStatus(person.getPaymentStatus());
            return repository.save(existing);
        }
        return null;
    }

    public void deletePerson(Long id) {
        repository.deleteById(id);
    }
}

