package com.alura.forohub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.alura.forohub.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
