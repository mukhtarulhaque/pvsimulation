package com.codehues.pvsolution.payloads;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ProjectDto {
	private int projectId;
	@NotNull
	private String project_name;
	@NotNull
	private String project_location;
	@NotNull
	private String project_longitude;
	@NotNull
	private String project_latitude;
	
	private Integer year;
	
	private DesignConfigDto designConfig;

	
	private UserDto user;
}
