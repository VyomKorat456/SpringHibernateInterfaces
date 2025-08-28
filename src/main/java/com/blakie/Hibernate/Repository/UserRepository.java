package com.blakie.Hibernate.Repository;

import com.blakie.Hibernate.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
