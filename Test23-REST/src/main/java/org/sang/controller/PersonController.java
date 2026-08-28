package org.sang.controller;

import org.sang.entity.Person;
import org.sang.service.PersonService;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService){
        this.personService = personService;
    }
    @RequestMapping("/person")
    //Http request for displaying all the person on the list
    @GetMapping
    public List<Person> getAll(){
        return personService.displayAll();
    }

    //Http request for displaying single person by id
    @GetMapping
    public Person displayId(Long id){
        return personService.displayById(id);
    }

    //Http request for Creating New Person
    @PostMapping
    public Person createPerson(@Valid @RequestBody Person person){
        return personService.createPerson(person);

    }

    //Http request for Updating the Person
    @PutMapping
    public Person updatePerson(@Valid @RequestBody Person person , @PathVariable Long id){
        return personService.updatePerson(person, id);
    }

    //Http Request for Deleting the Person
    @DeleteMapping
    public void deletePerson(@PathVariable Long id){
        personService.deletePerson(id);
    }
}
