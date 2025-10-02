package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.entities.ResultTable2;

public interface ResultTable2Repo extends JpaRepository<ResultTable2, Integer> {
	List<ResultTable2> findByYear(Integer year);
	List<ResultTable2> findByProject(Project project);
	List<ResultTable2> findByProjectAndYear(Project project, Integer year);
}
