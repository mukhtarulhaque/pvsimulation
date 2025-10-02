package com.codehues.pvsolution.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.IrradiationDto;
import com.codehues.pvsolution.services.IrradiationService;


@RestController
@RequestMapping("api/irr")
public class IrradiationController {

	@Autowired
	private IrradiationService irradiationService;

	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/create/{projectId}")
	public ResponseEntity<ApiResponse> createIrradData(@RequestBody List<IrradiationDto> irradDto,
			@PathVariable Integer projectId) {
		ApiResponse response = this.irradiationService.createIrradiation(irradDto, projectId);
		return new ResponseEntity<ApiResponse>(response, HttpStatus.OK);
	}

	@CrossOrigin(origins = "http://localhost:3000")
	@PutMapping("/update/{irrad_id}")
	public ResponseEntity<IrradiationDto> updateData(@RequestBody IrradiationDto irradiationDto,
			@PathVariable Integer irrad_id) {
		IrradiationDto updatedData = this.irradiationService.updateIrradiation(irradiationDto, irrad_id);
		return new ResponseEntity<IrradiationDto>(updatedData, HttpStatus.OK);
	}

	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/")
	public ResponseEntity<List<IrradiationDto>> getAll() {
		List<IrradiationDto> irrData = this.irradiationService.getAllIrradiationData();
		return new ResponseEntity<List<IrradiationDto>>(irrData, HttpStatus.OK);
	}

	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/year/{year}")
	public ResponseEntity<List<IrradiationDto>> getAllByYear(@PathVariable Integer year) {
		List<IrradiationDto> irrData = this.irradiationService.getDataByYear(year);
		return new ResponseEntity<List<IrradiationDto>>(irrData, HttpStatus.OK);
	}

}
