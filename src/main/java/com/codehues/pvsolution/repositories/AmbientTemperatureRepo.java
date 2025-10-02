package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.AmbientTemperature;
import com.codehues.pvsolution.entities.Project;

public interface AmbientTemperatureRepo extends JpaRepository<AmbientTemperature, Integer> {
	List<AmbientTemperature> findByYear(Integer year);
	List<AmbientTemperature> findByProject(Project project);
}
