package org.hartford.spring_mapping.controller;

import org.hartford.spring_mapping.model.Passport;
import org.hartford.spring_mapping.model.Person;
import org.hartford.spring_mapping.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {
    @Autowired
    PersonRepository personRepository;

    @PostMapping
    public Person addPerson(@RequestBody Person p){
        return personRepository.save(p);
    }

    @GetMapping
    public List<Person> findAll(){
        return personRepository.findAll();
    }

    @GetMapping("/{id}")
    public Person findById(@PathVariable Long id){
        return personRepository.findById(id).orElse(null);
    }

    @GetMapping("/person/{id}")
    public Passport getPassportByPersonId(@PathVariable Long id){
        Person p = personRepository.findById(id).orElse(null);
        return p.getPassport();
    }

    @DeleteMapping("/{id}")
    public boolean deleteById(@PathVariable Long id){
        if(personRepository.existsById(id)) {
            personRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
