package com.codehues.pvsolution.utils;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class SkyIrradiance {
	private double ghi;
    private double dni;
    private double dhi;
    private String month;
}
