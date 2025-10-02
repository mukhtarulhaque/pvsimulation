package com.codehues.pvsolution.services.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codehues.pvsolution.entities.DesignConfig;
import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.entities.User;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.ProjectDto;
import com.codehues.pvsolution.repositories.DesignConfigRepo;
import com.codehues.pvsolution.repositories.ProjectRepo;
import com.codehues.pvsolution.repositories.UserRepo;
import com.codehues.pvsolution.services.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	private ProjectRepo projectRepo;

	@Autowired
	private DesignConfigRepo configRepo;

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public ProjectDto createProject(ProjectDto projectDto, Integer designId, Integer userId) {
		User user = this.userRepo.findById(userId).
				orElseThrow(()-> new ResourceNotFoundException("User", "User ID:", userId));
		
		Project project = this.modelMapper.map(projectDto, Project.class);
		DesignConfig config = this.configRepo.findById(designId)
				.orElseThrow(() -> new ResourceNotFoundException("Design Config", "design config ID :", designId));
		project.setDesignConfig(config);
		project.setUser(user);
		Project savedProject = this.projectRepo.save(project);
		return this.modelMapper.map(savedProject, ProjectDto.class);
	}

	@Override
	public ProjectDto updateProject(ProjectDto project, Integer projectId) {

		Project projectToBeUpdated = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project ", " Project ID", projectId));
		projectToBeUpdated.setProject_name(project.getProject_name());
		
		projectToBeUpdated.setProject_location(project.getProject_location());
		projectToBeUpdated.setProject_longitude(project.getProject_longitude());
		projectToBeUpdated.setProject_latitude(project.getProject_latitude());
		this.projectRepo.save(projectToBeUpdated);
		return this.modelMapper.map(projectToBeUpdated, ProjectDto.class);
	}

	@Override
	public ProjectDto getProjectById(Integer projectId) {
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project ", " Project ID ", projectId));
		return this.modelMapper.map(project, ProjectDto.class);
	}

	@Override
	public List<ProjectDto> getAllProjects() {
		List<Project> projects = this.projectRepo.findAll();
		List<ProjectDto> projectDtos = projects.stream().map(project -> this.modelMapper.map(project, ProjectDto.class))
				.collect(Collectors.toList());
		return projectDtos;
	}

	@Override
	public void deleteProject(Integer projectId) {
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project ", " project ID ", projectId));
		this.projectRepo.delete(project);

	}

//	@Override
//	public ProjectDto updateProjectWithReport(ProjectDto project, Integer projectId, Integer reportId) {
//		Project projectToBeUpdated = this.projectRepo.findById(projectId)
//				.orElseThrow(() -> new ResourceNotFoundException("Project ", " Project ID", projectId));
//		Report report = this.reportRepo.findById(reportId)
//				.orElseThrow(() -> new ResourceNotFoundException("Report ", " with ID :", reportId));
//		projectToBeUpdated.setProject_name(project.getProject_name());
//		projectToBeUpdated.setProject_location(project.getProject_location());
//		projectToBeUpdated.setProject_longitude(project.getProject_longitude());
//		projectToBeUpdated.setProject_latitude(project.getProject_latitude());
//		projectToBeUpdated.setReport(report);
//		this.projectRepo.save(projectToBeUpdated);
//		return this.modelMapper.map(projectToBeUpdated, ProjectDto.class);
//	}

	@Override
	public List<ProjectDto> getAllProjectByUser(Integer userId) {
		User user = this.userRepo.findByUserId(userId);
		//System.out.println("User Name is = "+user.getName());
		//User user = this.modelMapper.map(userDto, User.class);
		List<Project> projects = this.projectRepo.findByUser(user);
//		System.out.println("Project List size is = "+projects.size());
//		for (Project item : projects) {
//            System.out.println("Project = "+item);
//        }
		List<ProjectDto> projectDtos = projects.stream().map(project->this.modelMapper.map(project, ProjectDto.class)).collect(Collectors.toList());
		return projectDtos;
	}
}
