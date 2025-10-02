package com.codehues.pvsolution.entities;

import java.math.BigDecimal;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name="result_table_2")
public class ResultTable2 {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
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
	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="project_id")
	private Project project;
}
