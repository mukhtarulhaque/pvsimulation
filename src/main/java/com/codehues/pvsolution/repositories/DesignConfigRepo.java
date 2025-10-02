package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.DesignConfig;
import com.codehues.pvsolution.entities.User;

public interface DesignConfigRepo extends JpaRepository<DesignConfig, Integer>{
	List<DesignConfig> findByUser(User user);
	
}