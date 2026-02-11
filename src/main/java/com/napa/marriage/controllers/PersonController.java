package com.napa.marriage.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.napa.marriage.entities.Person;
import com.napa.marriage.services.PersonService;

@RestController
@RequestMapping("/api/Persons")
@CrossOrigin("*")
public class PersonController {

	@Autowired
    private PersonService service;


    @GetMapping
    public List<Person> getAll() {
        return service.getAllPersons();
    }

    @GetMapping("/{id}")
    public Person getById(@PathVariable Long id) {
        return service.getPersonById(id);
    }

    @PostMapping
    public Person create(@RequestBody Person Person) {
        return service.savePerson(Person);
    }

    @PutMapping("/{id}")
    public Person update(@PathVariable Long id, @RequestBody Person Person) {
        return service.updatePerson(id, Person);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deletePerson(id);
        return "Deleted Successfully";
    }
}
