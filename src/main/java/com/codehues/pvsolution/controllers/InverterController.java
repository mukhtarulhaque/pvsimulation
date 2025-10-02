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
import com.codehues.pvsolution.payloads.InverterModuleDto;
import com.codehues.pvsolution.services.InverterModuleService;

@RestController
@RequestMapping("api/inverter")
public class InverterController {
	
	@Autowired
	private InverterModuleService inverterModuleService;
	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/create")
	public ResponseEntity<InverterModuleDto> createInverter(@RequestBody InverterModuleDto inverterModuleDto){
		InverterModuleDto inverterModuleDto2 = this.inverterModuleService.createInverter(inverterModuleDto);
		return new ResponseEntity<InverterModuleDto>(inverterModuleDto2,HttpStatus.CREATED);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@DeleteMapping("/delete/{inverterId}")
	public ResponseEntity<ApiResponse> deleteInverter(@PathVariable Integer inverterId){
		this.inverterModuleService.deleteInverterModule(inverterId);
		return new ResponseEntity<ApiResponse>(new ApiResponse("Inverter Deleted Successfully",true),HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/")
	public ResponseEntity<List<InverterModuleDto>> getAllInverters(){
		List<InverterModuleDto> allInverters = this.inverterModuleService.findAllInverterModules();
		return new ResponseEntity<List<InverterModuleDto>>(allInverters,HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/{inverterId}")
	public ResponseEntity<InverterModuleDto> getById(@PathVariable Integer inverterId){
		InverterModuleDto allInverters = this.inverterModuleService.getInverterById(inverterId);
		return new ResponseEntity<InverterModuleDto>(allInverters,HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@PutMapping("/updatewithpv/inverter/{inverterId}/pvmodule/{pvmoduleId}")
	public ResponseEntity<InverterModuleDto> updateInverter(@RequestBody InverterModuleDto inverterModuleDto, 
			@PathVariable Integer inverterId, @PathVariable Integer pvmoduleId){
		InverterModuleDto inverterModuleDto2 = this.inverterModuleService.updateInverterWithPVModule(inverterModuleDto, inverterId, pvmoduleId);
		return new ResponseEntity<InverterModuleDto>(inverterModuleDto2,HttpStatus.CREATED);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@PutMapping("/update/inverter/{inverterId}")
	public ResponseEntity<InverterModuleDto> updateInverterOnly(@RequestBody InverterModuleDto inverterModuleDto, 
			@PathVariable Integer inverterId){
		InverterModuleDto inverterModuleDto2 = this.inverterModuleService.updateInverter(inverterModuleDto, inverterId);
		return new ResponseEntity<InverterModuleDto>(inverterModuleDto2,HttpStatus.CREATED);
	}
	
	
}
