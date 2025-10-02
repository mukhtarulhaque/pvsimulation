package com.codehues.pvsolution.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "inverter_module")
public class InverterModule {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="inverter_ID")
	private int inverter_id;
	private String type;
	private String manufacturer;
	private String model;
	private double max_pv_input_voltage;
	private float min_pv_input_voltage;
	private double nominal_pv_input_voltage;
	private int mpp_volatge_range_start;
	private int mpp_volatge_range_end;
	private int mpp_volatge_range_nominal_power_start;
	private int mpp_volatge_range_nominal_power_end;
	private int no_mpp_inputs;
	private int max_no_input_connector;
	private int max_pv_input_current;
	private int max_dc_isc;
	private int ac_op_power;
	private int max_ac_op_current;
	private int ac_voltage_range_start;
	private int ac_voltage_range_end;
	private int unit_nom_power;
	private int no_inverters;
	private int total_power;
	private int max_powerAtGivenTemp;
	private int maximumPower;
	private float pnomRatio;
	/*Parameters for Array virtual energy at MPP*/
	private Double inverterLossDuringOperation;//in MWh, in percentage
	private Double inverterLossOverNominalInverterPower;
	private Double inverterLossDueToMaxInputCurrent;
	private Double inverterLossOverNominalInverterVoltage;
	private Double inverterLossDueToPowerThreshold;
	private Double inverterLossDueToVoltageThreshold;
	private Double nightConsumption;
	/*Parameters for Available Energy at Inverter Output*/
	private Double auxiliaries;//in MWh, in percentage
	private Double acOhmicLoss;
	private Double mediumVoltageTransfoLoss;
	private Double mvLineOhmicLoss;
	private Double highVoltageTransfoLoss;
	private Double hvLineOhmicLoss;
	private Double systemUnavailability;
	private Double unusedEnergy;

}
