package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.entities.ResultTable;

public interface ResultTableRepo extends JpaRepository<ResultTable, Integer> {
	List<ResultTable> findByYear(Integer year);
	List<ResultTable> findByProject(Project project);
	List<ResultTable> findByProjectAndYear(Project project, Integer year);
}
