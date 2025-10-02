package com.codehues.pvsolution.payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BifacialDto {
	private Integer id;
	private Double globalIncidentOnGround;
	private Double viewFactor;
	private Double skyDiffuse;
	private Double effectiveBeam;
	private Double shaddingLoss;
	private ProjectDto project;
}
