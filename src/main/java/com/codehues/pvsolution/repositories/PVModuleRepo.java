package com.codehues.pvsolution.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.PVModule;

public interface PVModuleRepo extends JpaRepository<PVModule, Integer>{
	List<PVModule> findPVModulesByManufacturerAndTypeOrderByManufacturerAsc(String manufacturer, String Type);
	
}
