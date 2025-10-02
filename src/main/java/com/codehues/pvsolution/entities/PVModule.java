package com.codehues.pvsolution.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "pv_module")
public class PVModule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "pv_ID")
	private int pvmodule_id;
	@NotNull
	private String manufacturer;
	@NotNull
	private String model;
	@NotNull
	private String type;
	@NotNull
	private int panel_wattage;
	@NotNull
	private float voltage_open_circuit_voc;
	@NotNull
	private float current_short_circuit_isc;
	@NotNull
	private float max_power_voltage_vmpp;
	@NotNull
	private float max_power_current_impp;
	@NotNull
	private float temp_coecient_of_pmax;
	@NotNull
	private float temp_coecient_of_voc;
	@NotNull
	private float temp_coecient_of_isc;
	@NotNull
	private float module_length;//in mm
	@NotNull
	private float module_breadth;//in mm
	@NotNull
	private float module_thickness;//in mm
	@NotNull
	private int unitNomPower;
	@NotNull
	private int no_modules;
	@NotNull
	private int modules_in_strings;
	@NotNull
	private int modules_in_series;
	@NotNull
	private double nominal_STC; //derived value.
	@NotNull
	private int modulearea; //unit in square meter
	@NotNull
	private double module_efficiency_at_stc;// in %
	//////////Array nominal energy (at STC effic.)///////////////
	private Double moduleDegradationLoss;//in MWh, in percentage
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

	/*
	 * @ManyToOne private DesignConfig designConfig;
	 */

	/*
	 * @ManyToOne private DesignConfig design;
	 */

}
