package com.codehues.pvsolution.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
//import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name="design_config")
public class DesignConfig {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int designId;
	private String designName;
	private int tilt;								//degree celsius
	private int azimuth;							//degree celsius
	private int tracking_axis_horizontal;			//degree celsius
	private double sheds_spacing;					//in meter
	private double tracker_spacing;					//in meter
	private double sheds_width;						//in meter
	private double tracker_width;					//in meter
	private int limit_profile_angle;				//degree celsius
	private double gcr;								//in percentage
	private double height_above_ground;				//in meter
	private double ground_albido;					//in percentage
	private double bifaciality_factor;				//in percentage
	private double rear_shading_factor;				//in percentage
	private double rear_mismatch_loss;				//in percentage
	private double shed_transparent_fraction;		//in percentage
	private double active_power;					//in MWac
	@Column(name="pnom_ratio")
	private float pnom_ratio;
	
	@ManyToOne(cascade=CascadeType.ALL,fetch = FetchType.LAZY)
	@JoinColumn(name="fk_pv_module_id")
	private PVModule pvModule;
	
	@ManyToOne(cascade=CascadeType.ALL,fetch = FetchType.LAZY)
	@JoinColumn(name="fk_inverter_module_id")
	private InverterModule inverter;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "fk_user")
	private User user;
	
	/*
	 * @ManyToOne private Project project;
	 */
	//manytoOne to project
}
