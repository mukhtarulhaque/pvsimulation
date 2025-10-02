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

import com.codehues.pvsolution.payloads.ResultResponse2;
import com.codehues.pvsolution.payloads.ResultTable2Dto;
import com.codehues.pvsolution.services.ResultTable2Service;

@RestController
@RequestMapping("api/finalresults")
public class ResultTable2Controller {
	@Autowired
	private ResultTable2Service resultTable2Service;

	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/create/{projectId}")
	public ResponseEntity<ResultResponse2> createResultTable(@PathVariable Integer projectId) {
		ResultResponse2 responseData = this.resultTable2Service.createResultTable2(projectId);
		return new ResponseEntity<ResultResponse2>(responseData,HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<ResultTable2Dto>> getResultsByProject(@PathVariable Integer projectId) {
		List<ResultTable2Dto> dtos = this.resultTable2Service.findByProjectId(projectId);
		return new ResponseEntity<List<ResultTable2Dto>>(dtos, HttpStatus.OK);
	}
	
}
