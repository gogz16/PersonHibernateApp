package a.syrov.personhibernateapp.controller;

import a.syrov.personhibernateapp.entity.Person;
import a.syrov.personhibernateapp.repository.PersonRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return repository.getPersonsByCity(city);
    }
}
