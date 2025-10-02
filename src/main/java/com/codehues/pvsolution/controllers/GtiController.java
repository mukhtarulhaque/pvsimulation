package com.codehues.pvsolution.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.EffectiveIrradiance;
import com.codehues.pvsolution.payloads.GtiVarDto;
import com.codehues.pvsolution.services.GtiService;

@RestController
@RequestMapping("api/gti")
public class GtiController {
	@Autowired
	private GtiService gtiService;
	
	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/create/lat/{lat}/lon/{lon}/id/{projectId}")
	public ResponseEntity<ApiResponse> createGlobIrradData(@RequestBody GtiVarDto gtiParams,@PathVariable double lat, @PathVariable double lon, @PathVariable Integer projectId) {

		ApiResponse response = this.gtiService.calculateGti(gtiParams,lat,lon,projectId);
		return new ResponseEntity<ApiResponse>(response, HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/eff/{projectId}")
	public ResponseEntity<EffectiveIrradiance> getTotalEffIrrad(@PathVariable Integer projectId) {
		Double effIrrad = this.gtiService.getTotalEffectiveIrradianceByProjectId(projectId);
		return new ResponseEntity<EffectiveIrradiance>(new EffectiveIrradiance(effIrrad,true), HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@DeleteMapping("/delete/id/{projectId}")
	public ResponseEntity<ApiResponse> deleteData(@PathVariable Integer projectId) {

		ApiResponse response = this.gtiService.deleteByProject(projectId);
		return new ResponseEntity<ApiResponse>(response, HttpStatus.OK);
	}
}
