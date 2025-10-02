package com.codehues.pvsolution.services;

import java.util.List;

import com.codehues.pvsolution.payloads.AmbientTemperatureDto;

public interface AmbientTemperatureService {
	AmbientTemperatureDto createAmbientTemp(AmbientTemperatureDto ambientTemperatureDto, Integer projectId);
	AmbientTemperatureDto updateAmbientTemp(AmbientTemperatureDto ambientTemperatureDto, Integer id );
	//List<AmbientTemperatureDto> getAllAmbTemp();
	List<AmbientTemperatureDto> getDataByYear(Integer year);
	List<AmbientTemperatureDto> getDataByProject(Integer projectId);
}
