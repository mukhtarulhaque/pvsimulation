package com.codehues.pvsolution.services;

import java.util.List;

import com.codehues.pvsolution.payloads.InverterModuleDto;

public interface InverterModuleService {
	InverterModuleDto createInverter(InverterModuleDto inverterModuleDto);
	InverterModuleDto updateInverterWithPVModule(InverterModuleDto inverterModuleDto, Integer inverterModuleId,Integer pvModuleId);
	InverterModuleDto updateInverter(InverterModuleDto inverterModuleDto,Integer inverterModuleId);
	InverterModuleDto getInverterById(Integer inverterId);
	List<InverterModuleDto> findAllInverterModules();
	void deleteInverterModule(Integer inverterId);
}
