package com.codehues.pvsolution.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Data
@Entity
@NoArgsConstructor
@Table(name="OWIrradiance")
public class OWIrradiance {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int owIrradianceId;
	private Double GHI;
	private Double DNI;
	private Double DHI;
	private Double lat;
	private Double lon;
	private String month;
	private int year;
	
    private int projectId;
}
