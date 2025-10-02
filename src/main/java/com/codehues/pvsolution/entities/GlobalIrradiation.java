package com.codehues.pvsolution.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Data
@Getter
@Setter
@Table(name = "global_irradiation")
public class GlobalIrradiation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NotNull
	private Integer year;
	
	@NotNull
	private Double globalHorIrradiation;
	
	@NotNull
	private Double globalIncident;
	@NotNull
	private Double irradianceLoss;
	@NotNull
	@Column(name = "IAM_factor")
	private Double iam_factor;

	@NotNull
	@Column(name = "soiling_loss_factor")
	private Double soilingLoss;

	@NotNull
	private Double groundReflection;

	@NotNull
	private Double effectiveIrradiation;//derived data - total of Global Hor for the year multiplied by all the other properties of this class

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "project_id")
	private Project project;
}
