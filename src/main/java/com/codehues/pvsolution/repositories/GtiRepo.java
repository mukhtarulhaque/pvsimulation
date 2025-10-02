package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.Gti;
import com.codehues.pvsolution.entities.Project;

public interface GtiRepo extends JpaRepository<Gti, Integer>{
	List<Gti> findByProjectAndYear(Project project,Integer year);
	List<Gti> findByProject(Project project);
}
