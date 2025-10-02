package com.codehues.pvsolution.services;

import java.util.List;

import com.codehues.pvsolution.payloads.ProjectDto;

public interface ProjectService {
	ProjectDto createProject(ProjectDto project, Integer designId, Integer userId);
	ProjectDto updateProject(ProjectDto project, Integer projectId);
//	ProjectDto updateProjectWithReport(ProjectDto project, Integer projectId, Integer reportId);
	ProjectDto getProjectById(Integer projectId);
	List<ProjectDto> getAllProjects();
	void deleteProject(Integer projectId);
	List<ProjectDto> getAllProjectByUser(Integer userId);
}
