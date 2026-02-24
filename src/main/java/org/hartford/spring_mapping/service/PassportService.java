package org.hartford.spring_mapping.service;

import org.hartford.spring_mapping.model.Passport;
import org.hartford.spring_mapping.model.Person;
import org.hartford.spring_mapping.repository.PassportRepository;
import org.hartford.spring_mapping.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PassportService {
    @Autowired
    private PassportRepository passportRepository;
    @Autowired
    private PersonRepository personRepository;

    public List<Passport> findAll(){
        return passportRepository.findAll();
    }

    public Passport findById(Long id){
        return passportRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid id"));
    }

    public Passport addPassport(Passport passport){
        return passportRepository.save(passport);
    }

    public Person getPersonByPassportId(Long id){
        Passport passport = passportRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid id"));
        return passport.getPerson();
    }

    public Passport bindPersonToPassport(Long passportId, Long personId){
        Passport passport = passportRepository.findById(passportId).orElseThrow(()->new RuntimeException("Invalid id"));
        Person person = personRepository.findById(personId).orElseThrow(()->new RuntimeException(("Invalid id")));
        passport.setPerson(person);
        return passportRepository.save(passport);
    }

    public boolean deleteById(Long id){
        if(passportRepository.existsById(id)) {
            passportRepository.deleteById(id);
            return true;
        }
        else
            return false;
    }
}
