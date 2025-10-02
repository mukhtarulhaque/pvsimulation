package com.codehues.pvsolution.payloads;

import java.math.BigDecimal;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Data
@NoArgsConstructor
public class ResultTable2Dto {
	private Integer id;
	private String month;
	private Integer year;
	private BigDecimal globalEffIrradiance;
	private BigDecimal arrNomEnrgy_MWh;
	private BigDecimal arrNomEnrgy_kWh_kWp_perMonth;
	private BigDecimal arrNomEnrgy_kWh_kWp_perDay;
	
	private BigDecimal energyAtMPPTMWh;
	private BigDecimal energyAtMPPTPerMonth;
	private BigDecimal energyAtMPPTPerDay;
	
	private BigDecimal availableEnergyAtInverterOutputMWh;
	private BigDecimal availableEnergyAtInverterOutputPerMonth;
	private BigDecimal availableEnergyAtInverterOutputPerDay;
	
	private BigDecimal eGridMWh;
	private BigDecimal eGridPerMonth;
	private BigDecimal eGridPerDay;
	
	private BigDecimal producedUsefulEnergy;
	private BigDecimal collectionLoss;
	private BigDecimal systemLoss;
	private BigDecimal performanceRatio;
	private ProjectDto project;
}