package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.Irradiation;
import com.codehues.pvsolution.entities.Project;

public interface IrradiationRepo extends JpaRepository<Irradiation, Integer> {
	List<Irradiation> findByYear(Integer year);
	List<Irradiation> findByProject(Project project);
	List<Irradiation> findByProjectAndYear(Project project,Integer year);
}
