package com.codehues.pvsolution.payloads;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Data
public class GtiDto {
	private Integer id;
	private String month;
	private Integer year;
	private Double ghi;
	private Double dni;
	private Double dhi;
	private Double solarZenithAngleDeg;
	private Double solarAzimuth;
	private Double cosTheta;
	private Double IAMFactor;
	private Double beam;
	private Double diffuse;
	private Double reflected;
	private Double gti;
	private Double gtiOptical;
	private Double effectiveIrradiance;
	private ProjectDto project;
}
