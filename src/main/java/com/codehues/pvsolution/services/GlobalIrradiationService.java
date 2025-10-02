package com.codehues.pvsolution.services;

import java.util.List;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.GlobalIrradiationDto;

public interface GlobalIrradiationService {
	ApiResponse createGlobalIrradiation(GlobalIrradiationDto globalIrradiationDto, Integer project_id);
	List<GlobalIrradiationDto> getAllGlobalIrradiation(Integer project_id);
	GlobalIrradiationDto getGlobalIrradiationByProjectAndYear(Integer projectId,Integer year);
}
