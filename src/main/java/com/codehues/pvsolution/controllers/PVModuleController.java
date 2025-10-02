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
import com.codehues.pvsolution.payloads.PVModuleDto;
import com.codehues.pvsolution.payloads.ResourceResponse;
import com.codehues.pvsolution.services.PVModuleService;

@RestController
@RequestMapping("api/pvmodules")
public class PVModuleController {
	
	@Autowired
	private PVModuleService pvModuleService;
	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/create")
	public ResponseEntity<ResourceResponse<PVModuleDto>> createPVModule(@RequestBody PVModuleDto pvModuleDto){
		PVModuleDto dto = this.pvModuleService.createPVModule(pvModuleDto);
		return new ResponseEntity<ResourceResponse<PVModuleDto>>(new ResourceResponse<PVModuleDto>("PV Module created", true, dto), HttpStatus.CREATED);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/{pvId}")
	public ResponseEntity<PVModuleDto> getPvModuleById(@PathVariable Integer pvId){
		PVModuleDto dto = this.pvModuleService.getPVModuleById(pvId);
		return new ResponseEntity<PVModuleDto>(dto,HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@PutMapping("/update/{pvId}")
	public ResponseEntity<PVModuleDto> updatePvModule(@RequestBody PVModuleDto pvModuleDto, @PathVariable Integer pvId){
		PVModuleDto updatedPvModule = this.pvModuleService.updatePvModuleDto(pvModuleDto, pvId);
		return new ResponseEntity<PVModuleDto>(updatedPvModule,HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/")
	public ResponseEntity<List<PVModuleDto>> getAllPV() {
		List<PVModuleDto> allPVModules = this.pvModuleService.getAllPVModule();
		return new ResponseEntity<List<PVModuleDto>>(allPVModules, HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@DeleteMapping("/delete/{pvId}")
	public ResponseEntity<ApiResponse> deleteModule(@PathVariable Integer pvId){
		this.pvModuleService.deletePVModule(pvId);
		return new ResponseEntity<ApiResponse>(new ApiResponse("PV Module deleted", true),HttpStatus.OK);
	}
	
	
}
