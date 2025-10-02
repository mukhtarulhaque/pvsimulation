package com.codehues.pvsolution.utils;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class IrradianceData {
	private SkyIrradiance clear_sky;
	private SkyIrradiance cloudy_sky;
}
