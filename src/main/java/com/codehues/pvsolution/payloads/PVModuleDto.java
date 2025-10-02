package com.codehues.pvsolution.payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PVModuleDto {
	private int pvmodule_id;
	private String manufacturer;
	private String model;
	private String type;
	private int panel_wattage;
	private float voltage_open_circuit_voc;
	private float current_short_circuit_isc;
	private float max_power_voltage_vmpp;
	private float max_power_current_impp;
	private float temp_coecient_of_pmax;
	private float temp_coecient_of_voc;
	private float temp_coecient_of_isc;
	private float module_length;// in mm
	private float module_breadth;// in mm
	private float module_thickness;// in mm
	private int unitNomPower;
	private int no_modules;
	private int modules_in_strings;
	private int modules_in_series;
	private double nominal_STC;
	private int modulearea; // unit in square meter
	private double module_efficiency_at_stc;// in %
	///////Array nominal energy (at STC effic.)///////////////
	private Double moduleDegradationLoss;// in MWh, in percentage
	private Double pvLossDueToIrradiance;
	private Double pvLossDueToTemperature;
	private Double moduleQualityLoss;
	private Double lightInducedDegradation;
	private Double mismatchLoss;
	private Double mismatchForBackIrradiance;
	private Double ohmicWiringLoss;
//	private float derived_vmpp;
//	private float derived_impp;
//	private float panel_wattage_MPP;
}
