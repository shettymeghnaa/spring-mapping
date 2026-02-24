package org.hartford.spring_mapping.controller;

import org.hartford.spring_mapping.model.Passport;
import org.hartford.spring_mapping.model.Person;
import org.hartford.spring_mapping.repository.PassportRepository;
import org.hartford.spring_mapping.repository.PersonRepository;
import org.hartford.spring_mapping.service.PassportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passports")
public class PassportController {
    @Autowired
    PassportService passportService;
    @Autowired
    PersonRepository personRepository;

    @PostMapping
    public Passport addPassPort(@RequestBody Passport passport){
        return passportService.addPassport(passport);
    }

    @GetMapping
    public List<Passport> getAll(){
        return passportService.findAll();
    }

    @GetMapping("/{id}")
    public Passport getById(@PathVariable Long id){
        return passportService.findById(id);
    }

    @GetMapping("/p/{id}")
    public Person getPersonBypassId(@PathVariable Long id){
        return passportService.getPersonByPassportId(id);
    }

    @PutMapping("/bind/{passportid}/{personid}")
    public Passport bindPersonToPassport(@PathVariable Long passportid, @PathVariable Long personid){
        return passportService.bindPersonToPassport(passportid,personid);
    }

    @DeleteMapping("/{id}")
    public boolean deleteByid(@PathVariable Long id){
        return passportService.deleteById(id);
    }
}
