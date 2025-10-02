package com.codehues.pvsolution.payloads;

import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserDto {
	private int userId;
	private String name;
	private String email;
	private String password;
	private Boolean session_status;
	private String role;
	private LocalDate start_date;
	
	//private List<Project> projects = new ArrayList<>();
}
