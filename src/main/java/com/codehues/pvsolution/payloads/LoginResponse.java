package com.codehues.pvsolution.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
	private Integer userId;
	private String message;
	private String email;
	private boolean succcess;
	
}
