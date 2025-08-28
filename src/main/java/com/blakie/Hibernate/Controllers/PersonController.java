package com.blakie.Hibernate.Controllers;

import com.blakie.Hibernate.Models.Person;
import com.blakie.Hibernate.Models.Students;
import com.blakie.Hibernate.Models.Teacher;
import com.blakie.Hibernate.Repository.PersonRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Person")
@RequiredArgsConstructor
public class PersonController {

    @Autowired
    private PersonRepo personrepo;

    @PostMapping("/Student")
    public Students addstudents(@RequestBody Students students){
        return personrepo.save(students);
    }

    @PostMapping("/Teacher")
    public Teacher addTeacher(@RequestBody Teacher teacher){
        return personrepo.save(teacher);
    }

    @GetMapping("/{id}")
    public Person getbyid(@PathVariable Long id){
        return personrepo.findById(id).orElse(null);
    }
    @GetMapping
    public List<Person> getpersons(){
        return personrepo.findAll();
    }


}
