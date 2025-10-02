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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.DesignConfigDto;
import com.codehues.pvsolution.services.DesignConfigService;

@RestController
@RequestMapping("api/design")
public class DesignConfigController {

	@Autowired
	private DesignConfigService configService;
	
	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("pv/{pvId}/inv/{invId}/user/{userId}/config")
	public ResponseEntity<DesignConfigDto> createDesignConfig(@RequestBody DesignConfigDto configDto, 
			@PathVariable Integer pvId,
			@PathVariable Integer invId,
			@PathVariable Integer userId
			){
		DesignConfigDto configDto2 = this.configService.createDesign(configDto,pvId,invId,userId);
		return new ResponseEntity<DesignConfigDto>(configDto2,HttpStatus.CREATED);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@DeleteMapping("/delete/{designId}")
	public ResponseEntity<ApiResponse> deleteDesign(@PathVariable Integer designId) {
		this.configService.deleteConfig(designId);
		return new ResponseEntity<ApiResponse>(new ApiResponse("Design Deleted Successfully", true), HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/")
	public ResponseEntity<List<DesignConfigDto>> getAllDesigns() {
		List<DesignConfigDto> allDesigns = this.configService.findAllDesign();
		return new ResponseEntity<List<DesignConfigDto>>(allDesigns, HttpStatus.OK);
	}	
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<DesignConfigDto>> getAllDesignsByUser(@PathVariable Integer userId) {
		List<DesignConfigDto> allDesigns = this.configService.findAllDesignByUser(userId);
		return new ResponseEntity<List<DesignConfigDto>>(allDesigns, HttpStatus.OK);
	}	
}
