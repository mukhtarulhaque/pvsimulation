package com.codehues.pvsolution.payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class GlobalIrradiationDto {
	private Integer id;
	private Integer year;
	private Double globalHorIrradiation;
	private Double globalIncident;
	private Double irradianceLoss;
	private Double iam_factor;
	private Double soilingLoss;
	private Double groundReflection;
	private Double effectiveIrradiation;//derived data - total of Global Hor for the year multiplied by all the other properties of this class
	private ProjectDto project;
}
