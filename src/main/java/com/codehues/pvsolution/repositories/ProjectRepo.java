package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.entities.User;

public interface ProjectRepo extends JpaRepository<Project, Integer>{
	List<Project> findByUser(User user);
}
