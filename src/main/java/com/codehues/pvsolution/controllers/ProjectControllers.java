package com.codehues.pvsolution.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.ProjectDto;
import com.codehues.pvsolution.services.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectControllers {

	@Autowired
	private ProjectService projectService;

	@CrossOrigin(origins = "http://localhost:3000")
	// POST - create project
	@PostMapping("/create/design/{designId}/user/{userId}")
	public ResponseEntity<ProjectDto> createProject(@Valid @RequestBody ProjectDto projectDto,
			@PathVariable Integer designId, @PathVariable Integer userId) {
		ProjectDto projDto = this.projectService.createProject(projectDto, designId, userId);
		return new ResponseEntity<>(projDto, HttpStatus.OK);
	}

	@CrossOrigin(origins = "http://localhost:3000")
	// PUT - update project
	@PutMapping("/update/{projectId}")
	public ResponseEntity<ProjectDto> updateProject(@RequestBody ProjectDto projectDto,
			@PathVariable Integer projectId) {
		ProjectDto updatedProject = this.projectService.updateProject(projectDto, projectId);
		return new ResponseEntity<ProjectDto>(updatedProject, HttpStatus.OK);
	}

//	@CrossOrigin(origins = "http://localhost:3000")
//	@PutMapping("/update/{projectId}/report/{reportId}")
//	public ResponseEntity<ProjectDto> updateProjectwithReport(@RequestBody ProjectDto projectDto,
//			@PathVariable Integer projectId, @PathVariable Integer reportId) {
//		ProjectDto updatedProject = this.projectService.updateProjectWithReport(projectDto, projectId, reportId);
//		return new ResponseEntity<ProjectDto>(updatedProject, HttpStatus.OK);
//	}

	@CrossOrigin(origins = "http://localhost:3000")
	// DELETE - delete project
	@DeleteMapping("/delete/{projectId}")
	public ResponseEntity<ApiResponse> deleteProject(@PathVariable Integer projectId) {
		this.projectService.deleteProject(projectId);
		return new ResponseEntity<ApiResponse>(new ApiResponse("Project Deleted Successfully", true), HttpStatus.OK);
	}

	@CrossOrigin(origins = "http://localhost:3000")
	// GET - find project
	@GetMapping("/")
	public ResponseEntity<List<ProjectDto>> getAllProjects() {
		List<ProjectDto> allProjects = this.projectService.getAllProjects();
		return new ResponseEntity<List<ProjectDto>>(allProjects, HttpStatus.OK);
	}

	// GET - find project
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/{projectId}")
	public ResponseEntity<ProjectDto> fetchProjectById(@PathVariable Integer projectId) {
		ProjectDto projectDto = this.projectService.getProjectById(projectId);
		return new ResponseEntity<ProjectDto>(projectDto, HttpStatus.OK);
	}

	// GET - find project
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/byuser/{userId}")
	public ResponseEntity<List<ProjectDto>> fetchProjectByUserId(@PathVariable Integer userId) {
		System.out.println("API hit successful");
		List<ProjectDto> projectDtos = this.projectService.getAllProjectByUser(userId);
//		for(ProjectDto item: projectDtos) {
//			System.out.println("projectDto = "+item);
//		}
		return new ResponseEntity<List<ProjectDto>>(projectDtos, HttpStatus.OK);
	}
}
