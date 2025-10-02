package com.codehues.pvsolution.services.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.codehues.pvsolution.entities.User;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.LoginDto;
import com.codehues.pvsolution.payloads.LoginResponse;
import com.codehues.pvsolution.payloads.SessionResponse;
import com.codehues.pvsolution.payloads.EmailDto;
import com.codehues.pvsolution.payloads.SignupResponse;
import com.codehues.pvsolution.payloads.UserDto;
import com.codehues.pvsolution.repositories.UserRepo;
import com.codehues.pvsolution.services.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepo userRepo;
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private ModelMapper modelMapper;
	
	enum Role{
		USER("USER"),
		ADMIN("ADMIN"),
		MASTER("MASTER");
		private final String role;
		Role(String role){
			this.role = role;
		}
		public String getRole() {
			return role;
		};
	}
	@Override
	public SignupResponse createUser(UserDto userDto) {
		User existinguser = this.userRepo.findByEmail(userDto.getEmail());
		if(existinguser==null) {
			String pwd = userDto.getPassword();
			userDto.setPassword(this.passwordEncoder.encode(pwd));
			userDto.setSession_status(false);
			userDto.setRole(Role.USER.getRole());
			userDto.setStart_date(LocalDate.now());
			User user = this.modelMapper.map(userDto, User.class);
			User savedUser = this.userRepo.save(user);
			return new SignupResponse("Registered Successfully!", this.modelMapper.map(savedUser, UserDto.class), true); 	
		}
		return  new SignupResponse("Email ID already registered!", userDto, false); 
	}

	@Override
	public List<UserDto> findAllUsers() {
		List<User> users = this.userRepo.findAll();
		List<UserDto> userDtos = users.stream().map(user -> this.modelMapper.map(user, UserDto.class))
				.collect(Collectors.toList());
		return userDtos;
	}

	@Override
	public LoginResponse loginUser(LoginDto loginDto) {
		User user = this.userRepo.findByEmail(loginDto.getEmail());
		if (user != null) {
			String password = loginDto.getPassword();
			String encodedPassword = user.getPassword();
			Boolean isPwdCorrect = passwordEncoder.matches(password, encodedPassword);
			if (isPwdCorrect) {
				Optional<User> fetchedUser = userRepo.findOneByEmailAndPassword(loginDto.getEmail(), encodedPassword);
				Integer userid= fetchedUser.get().getUserId();
				
				if (fetchedUser.isPresent()) {
					UserDto userDto = this.modelMapper.map(user, UserDto.class);
					startSession(userDto);
					return new LoginResponse(userid,"Login Successful",userDto.getEmail(), true);
				} else {
					return new LoginResponse(0,"Login Failed","", false);
				}
			} else {
				return new LoginResponse(0,"Password not matched", "",false);
			}
		} else {
			return new LoginResponse(0,"User not registered", "",false);
		}
	}

	@Override
	public SessionResponse getSessionStatus(EmailDto roleDto) {
		User user = this.userRepo.findByEmail(roleDto.getEmail());
		if(user==null)
			return new SessionResponse("User does not exist!", false);
		Boolean sessionStatus = user.getSession_status();
		return new SessionResponse("User Login Status!",sessionStatus);
	}

	@Override
	public UserDto startSession(UserDto userDto) {
		//Boolean session_stat = userDto.getSession_status();
		userDto.setSession_status(true);
		User user = this.modelMapper.map(userDto, User.class);
		User savedUser = this.userRepo.save(user);
		return this.modelMapper.map(savedUser, UserDto.class);
	}

	@Override
	public SessionResponse logOutUser(LoginDto loginDto) {
		//Boolean session_stat = userDto.getSession_status();
		User user = this.userRepo.findByEmail(loginDto.getEmail());
		if(user==null) {
			return new SessionResponse("User does not exists!",false);
		}
		user.setSession_status(false);
		this.userRepo.save(user);	
		return new SessionResponse("User Logged Out Successfully",true);
	}
	@Override
	public String getRole(EmailDto roleDto) {
		User user = this.userRepo.findByEmail(roleDto.getEmail());
		String role = user.getRole();
		return role;
	}

	@Override
	public UserDto getUserById(Integer userId) {
		User user = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User ", " user ID ", userId));
		UserDto userdto = this.modelMapper.map(user, UserDto.class);
		return userdto;
	}

	@Override
	public SignupResponse updateRole(EmailDto emailDto, String role) {
		// TODO Auto-generated method stub
		User user = this.userRepo.findByEmail(emailDto.getEmail());
		user.setRole(role);
		this.userRepo.save(user);
		UserDto savedUser = this.modelMapper.map(user, UserDto.class);
		return new SignupResponse("Role updated successfully",savedUser,true);
	}

	@Override
	public UserDto deleteUser(Integer userId) {
		// TODO Auto-generated method stub
		User user = this.userRepo.findByUserId(userId);
		this.userRepo.delete(user);
		return this.modelMapper.map(user, UserDto.class);
	}

	@Override
	public UserDto getUserByEmail(EmailDto emailId) {
		// TODO Auto-generated method stub
		String emailAddress = emailId.getEmail();
		User user = this.userRepo.findByEmail(emailAddress);
		UserDto userDto = this.modelMapper.map(user,UserDto.class);
		return userDto;
	}

}
