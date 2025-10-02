package com.codehues.pvsolution.payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class OWIrradianceDto {
	private Double GHI;
	private Double DNI;
	private Double DHI;
	private Double lat;
	private Double lon;
	private String month;
	private int year;
	private int projectId;
}
