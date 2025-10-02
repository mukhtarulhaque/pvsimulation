package com.codehues.pvsolution.entities;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="userdetails")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId;
	private String name;
	private String email;
	private String password;
	private Boolean session_status;
	private String role;
	@Column(name="user_created_on")
	private LocalDate start_date;
	
	/*
	 * @OneToMany(mappedBy = "user", cascade = CascadeType.ALL) private
	 * List<Project> projects = new ArrayList<>();
	 * 
	 * @OneToMany(mappedBy = "user", cascade = CascadeType.ALL) private
	 * List<DesignConfig> designs = new ArrayList<>();
	 */
	//@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    //private List<Subscription> subscriptions;
}
