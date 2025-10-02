package com.codehues.pvsolution.payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AmbientTemperatureDto {
	private int id;
    private Integer year;
    private String month;
    private Double ambTemp;
	private ProjectDto project;
}
