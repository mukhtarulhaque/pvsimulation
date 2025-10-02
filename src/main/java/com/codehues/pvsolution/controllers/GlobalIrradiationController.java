package com.codehues.pvsolution.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.GlobalIrradiationDto;
import com.codehues.pvsolution.services.GlobalIrradiationService;

@RestController
@RequestMapping("api/globirr")
public class GlobalIrradiationController {

	@Autowired
	private GlobalIrradiationService globalIrradiationService;

	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/create/{projectId}")
	public ResponseEntity<ApiResponse> createGlobIrradData(@RequestBody GlobalIrradiationDto glob_irr,
			@PathVariable Integer projectId) {

		ApiResponse response = this.globalIrradiationService.createGlobalIrradiation(glob_irr, projectId);
		return new ResponseEntity<ApiResponse>(response, HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/project/{projectId}/year/{year}")
	public ResponseEntity<GlobalIrradiationDto> getByProjectAndYear(@PathVariable Integer projectId, @PathVariable Integer year) {
		GlobalIrradiationDto dto = this.globalIrradiationService.getGlobalIrradiationByProjectAndYear(projectId, year);
		return new ResponseEntity<GlobalIrradiationDto>(dto, HttpStatus.OK);
	}
}
