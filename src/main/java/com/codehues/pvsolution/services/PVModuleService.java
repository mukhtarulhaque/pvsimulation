package com.codehues.pvsolution.services;

import java.util.List;


import com.codehues.pvsolution.payloads.PVModuleDto;


public interface PVModuleService {
	PVModuleDto createPVModule(PVModuleDto pvModuleDto);
	PVModuleDto updatePvModuleDto(PVModuleDto pvModuleDto,Integer pvModule_id);
	PVModuleDto getPVModuleById(Integer pvModule_id);
	List<PVModuleDto> getAllPVModule();
	List<PVModuleDto> findPVModuleByManufactuererAndType(String manufacturer, String type);
	List<PVModuleDto> getAllPV();
	void deletePVModule(Integer pvModule_id);
}
