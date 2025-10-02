package com.codehues.pvsolution.payloads;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ResourceResponse<T> {
	
	private String message;
	private boolean success;
	T resource;
	public ResourceResponse(String msg, boolean success, T resource){
		this.message = msg;
		this.success = success;
		this.resource = resource;
	}

}
