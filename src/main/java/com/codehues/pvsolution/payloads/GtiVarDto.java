package com.codehues.pvsolution.payloads;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Data
public class GtiVarDto {
	private Integer tiltDeg;
	private Integer panelAzimuthDeg;
	private Double  albedo;
	private Double  iamB0;
	private Double  soilingLossFrac;
	private Double  shadingLossFrac;
	private Double  otherOpticalLossFrac;
	private Double  systemLossFrac;
}
