package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.OWIrradiance;
//import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.entities.Project;

public interface OWIrradianceRepo extends JpaRepository<OWIrradiance, Integer>{
	List<OWIrradiance> findByYear(Integer year);
	List<OWIrradiance> findByLatAndLon(double lat, double lon);
	//List<OWIrradiance> findByProjectAndYear(Project project,Integer year);
	List<OWIrradiance> findByLatAndLonAndProjectId(double lat, double lon,Integer projectId);
	
	List<OWIrradiance> findByProjectId(Integer projectId);
}
