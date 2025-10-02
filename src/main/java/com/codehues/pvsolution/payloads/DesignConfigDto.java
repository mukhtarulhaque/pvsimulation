package com.codehues.pvsolution.payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DesignConfigDto {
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
	private float pnom_ratio;
	private PVModuleDto pvModule;
	private InverterModuleDto inverter;
	private UserDto user;
}
