package com.codehues.pvsolution.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Data
@NoArgsConstructor
@Table(name="GTI")
public class Gti {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "project_id")
	private Project project;
}
