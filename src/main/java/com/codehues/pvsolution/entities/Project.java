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
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
@Table(name = "project")
public class Project {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int projectId;

	private String project_name;

	private String project_location;

	private String project_longitude;

	private String project_latitude;
	
	private Integer year;

	// private String pnomRatio;

	// private String inverter_design_type;
	/*
	 * @OneToOne(cascade = CascadeType.ALL)
	 * 
	 * @JoinColumn(name = "fk_pv_module") private PVModule pv_module;
	 */

	/*
	 * @OneToMany(mappedBy = "project", cascade = CascadeType.ALL) private
	 * List<Report> reports = new ArrayList<>();
	 */

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "fk_design_config")
	private DesignConfig designConfig;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "fk_user")
	private User user;
	
	

}
