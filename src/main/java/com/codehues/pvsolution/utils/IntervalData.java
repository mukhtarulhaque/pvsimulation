package com.codehues.pvsolution.utils;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class IntervalData {
	private String start;
    private String end;
    private IrradianceData avg_irradiance;
    private IrradianceData max_irradiance;
    private IrradianceData irradiation;
}
