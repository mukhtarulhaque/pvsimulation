package com.codehues.pvsolution.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@SuppressWarnings("serial")
public class ResourceNotFoundException extends RuntimeException{
	public ResourceNotFoundException(String resourceName, String fieldName, int fieldId) {
		super(String.format("%s not found with %s: %s", resourceName,fieldName,fieldId));
		this.resourceName = resourceName;
		this.fieldName = fieldName;
		this.fieldId = fieldId;
	}
	private String resourceName;
	private String fieldName;
	private int fieldId;
}
