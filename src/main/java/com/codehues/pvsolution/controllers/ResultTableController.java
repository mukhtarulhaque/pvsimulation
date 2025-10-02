package com.codehues.pvsolution.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codehues.pvsolution.payloads.ResultResponse;
import com.codehues.pvsolution.payloads.ResultTableDto;
import com.codehues.pvsolution.services.ResultTableService;

@RestController
@RequestMapping("api/results")
public class ResultTableController {

	@Autowired
	private ResultTableService resultTable1Service;

	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/create/{projectId}")
	public ResponseEntity<ResultResponse> createReport(@PathVariable Integer projectId) {
		ResultResponse responseData = this.resultTable1Service.createResultTable(projectId);
		return new ResponseEntity<ResultResponse>(responseData,HttpStatus.OK);
	}
	
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<ResultTableDto>> getResultsByProject(@PathVariable Integer projectId) {
		List<ResultTableDto> dtos = this.resultTable1Service.findByProjectId(projectId);
		return new ResponseEntity<List<ResultTableDto>>(dtos, HttpStatus.OK);
	}
	
}
