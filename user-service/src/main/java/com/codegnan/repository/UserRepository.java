package com.codegnan.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.models.User;


public interface UserRepository extends JpaRepository<User, Integer>{

	Optional<User> findByCredentialUsername(String username);
}
