package com.codehues.pvsolution.services;

import java.util.List;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.GtiDto;
import com.codehues.pvsolution.payloads.GtiVarDto;

public interface GtiService {
	ApiResponse calculateGti(GtiVarDto gtiVars, Double lat, Double lon, Integer projectId);
	Double getTotalEffectiveIrradianceByProjectId(Integer projectId);
	ApiResponse deleteByProject(Integer projectId);
	List<GtiDto> findByProject(Integer projectId);
}
