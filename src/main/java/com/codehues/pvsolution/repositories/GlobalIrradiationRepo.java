package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.GlobalIrradiation;
import com.codehues.pvsolution.entities.Project;

public interface GlobalIrradiationRepo extends JpaRepository<GlobalIrradiation, Integer> {
	List<GlobalIrradiation> findByProject(Project project);
	GlobalIrradiation findByProjectAndYear(Project project,Integer year);
}
