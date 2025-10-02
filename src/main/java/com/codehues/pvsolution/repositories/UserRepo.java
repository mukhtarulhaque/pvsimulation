package com.codehues.pvsolution.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.User;

public interface UserRepo extends JpaRepository<User, Integer>{
	User findByEmail(String email);
	User findByUserId(Integer id);
	Optional<User> findOneByEmailAndPassword(String email, String password);
}
