package com.codehues.pvsolution.services;

import java.util.List;

import com.codehues.pvsolution.payloads.LoginDto;
import com.codehues.pvsolution.payloads.LoginResponse;
import com.codehues.pvsolution.payloads.SessionResponse;
import com.codehues.pvsolution.payloads.EmailDto;
import com.codehues.pvsolution.payloads.SignupResponse;
//import com.codehues.pvsolution.payloads.RoleDto;
import com.codehues.pvsolution.payloads.UserDto;

public interface UserService {
	SignupResponse createUser(UserDto user);
	List<UserDto> findAllUsers();
	LoginResponse loginUser(LoginDto loginDto);
	SessionResponse getSessionStatus(EmailDto emailDto);
	String getRole(EmailDto emailId);
	UserDto startSession(UserDto user);
	UserDto getUserById(Integer userId);
	UserDto getUserByEmail(EmailDto emailId);
	SessionResponse logOutUser(LoginDto loginDto);
	SignupResponse updateRole(EmailDto emailId, String role);
	UserDto deleteUser(Integer userId);
}
