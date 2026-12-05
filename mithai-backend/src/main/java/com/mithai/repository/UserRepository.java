package com.mithai.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mithai.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);

}