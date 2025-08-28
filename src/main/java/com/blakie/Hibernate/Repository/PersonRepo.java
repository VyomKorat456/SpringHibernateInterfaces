package com.blakie.Hibernate.Repository;

import com.blakie.Hibernate.Models.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepo extends JpaRepository<Person, Long> {

}
