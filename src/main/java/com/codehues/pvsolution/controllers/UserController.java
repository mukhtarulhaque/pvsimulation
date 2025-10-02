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
import com.codehues.pvsolution.payloads.LoginDto;
import com.codehues.pvsolution.payloads.LoginResponse;
import com.codehues.pvsolution.payloads.EmailDto;
import com.codehues.pvsolution.payloads.RoleResponse;
import com.codehues.pvsolution.payloads.SessionResponse;
import com.codehues.pvsolution.payloads.SignupResponse;
import com.codehues.pvsolution.payloads.UserDto;
import com.codehues.pvsolution.services.UserService;

@RestController
@RequestMapping("api/users")
@CrossOrigin
public class UserController {

	@Autowired
	private UserService userService;
	
	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/save")
	public ResponseEntity<SignupResponse> registerUser(@RequestBody UserDto userDto){
		SignupResponse signup = this.userService.createUser(userDto);
		if(signup.getSuccess())
			return new ResponseEntity<SignupResponse>( signup,HttpStatus.OK);
		else
			return new ResponseEntity<SignupResponse>( signup,HttpStatus.FORBIDDEN);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/")
	public ResponseEntity<List<UserDto>> getAllUsers(){
		List<UserDto> users = this.userService.findAllUsers();
		return new ResponseEntity<List<UserDto>>(users,HttpStatus.OK);
	}
	
	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginDto loginDto){
		LoginResponse loginResponse  = this.userService.loginUser(loginDto);
		if(loginResponse.isSucccess())
			return new ResponseEntity<LoginResponse>(loginResponse,HttpStatus.OK);
		else
			return new ResponseEntity<LoginResponse>(loginResponse,HttpStatus.UNAUTHORIZED);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/session")
	public ResponseEntity<ApiResponse> getSession(@RequestBody EmailDto emailDto){
		SessionResponse sessionStatus = this.userService.getSessionStatus(emailDto);
		return new ResponseEntity<ApiResponse>(new ApiResponse(sessionStatus.getMessage(),sessionStatus.getSession()),HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/role/{email}")
	public ResponseEntity<RoleResponse> getRole(@PathVariable String email){
		String user_role = this.userService.getRole(new EmailDto(email));
		return new ResponseEntity<RoleResponse>(new RoleResponse("User Role", user_role),HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/{email}")
	public ResponseEntity<UserDto> getUserByEmail(@PathVariable String email){
		UserDto userDto = this.userService.getUserByEmail(new EmailDto(email));
		return new ResponseEntity<UserDto>(userDto,HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@PutMapping("/logout")
	public ResponseEntity<ApiResponse> logoutUser(@RequestBody LoginDto loginDto){
		SessionResponse sessionStatus=this.userService.logOutUser(loginDto);
		return new ResponseEntity<ApiResponse>(new ApiResponse(sessionStatus.getMessage(),sessionStatus.getSession()),HttpStatus.OK);
	}
	
	@CrossOrigin(origins = "http://localhost:3000")
	@PutMapping("/updaterole/{role}")
	public ResponseEntity<SignupResponse> updateRole(@RequestBody EmailDto emailDto, @PathVariable String role){
		SignupResponse roleUpdated = this.userService.updateRole(emailDto, role);
		return new ResponseEntity<SignupResponse>(roleUpdated,HttpStatus.OK);
	}
	
	@CrossOrigin(origins="http://localhost:3000")
	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<UserDto> deleteUser(@PathVariable Integer userId){
		UserDto deletedUser = this.userService.deleteUser(userId);
		return new ResponseEntity<UserDto>(deletedUser,HttpStatus.OK);
	}
}
