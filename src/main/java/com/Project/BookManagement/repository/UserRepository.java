package com.Project.BookManagement.repository;

import com.Project.BookManagement.entity.User;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Long, User> {

    Optional<User> findByUsername(String username);

    boolean existByUsername(String username);
}
