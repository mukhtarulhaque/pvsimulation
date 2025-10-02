package com.codehues.pvsolution.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.services.OWIrradianceService;

@RestController
@RequestMapping("api/owirr")
public class OWIrradianceController {
	@Autowired
	private OWIrradianceService owIrradianceService;
	
	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/create/lat/{lat}/lon/{lon}/tz/{tz}/year/{year}/project/{projectId}")
	public ResponseEntity<ApiResponse> populateIrradiance(
			@PathVariable double lat, 
			@PathVariable double lon,
			@PathVariable String tz,
			@PathVariable Integer year,
			@PathVariable Integer projectId){
		ApiResponse response = this.owIrradianceService.createIrradiance(lat,lon,tz,year, projectId);
		return new ResponseEntity<ApiResponse>(response,HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@DeleteMapping("/delete/id/{projectId}")
	public ResponseEntity<ApiResponse> deleteData(@PathVariable Integer projectId) {
		ApiResponse response = this.owIrradianceService.deleteByProjectId(projectId);
		return new ResponseEntity<ApiResponse>(response, HttpStatus.OK);
	}
}
