package org.sang.service;

import org.sang.entity.Person;
import org.sang.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {
    private final PersonRepository personRepository;

    public PersonService (PersonRepository personRepository){
        this.personRepository = personRepository;
    }

    //Display All the Person
    public List<Person> displayAll(){
        return personRepository.findAll();
    }

    //Display Person by ID
    public Person displayById(Long id){
        return personRepository.findOne(id);
    }

    //Create New Person
    public Person createPerson(Person person){
        return personRepository.save(person);
    }

    //Update the Existing Person
    public Person updatePerson(Person updatedPerson, Long id){
        Person existingPerson = personRepository.findOne(id);
        existingPerson.setName(updatedPerson.getName());
        existingPerson.setAddress(updatedPerson.getAddress());
        existingPerson.setAge(updatedPerson.getAge());
        return personRepository.save(updatedPerson);
    }

    //Delete the Existing Person
    public void deletePerson(Long id){
        personRepository.delete(id);
    }

}
