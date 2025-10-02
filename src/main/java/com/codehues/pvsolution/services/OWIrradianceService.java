package com.codehues.pvsolution.services;

import java.util.List;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.OWIrradianceDto;

public interface OWIrradianceService {
	ApiResponse createIrradiance(double lat,double lon, String tz,int year,Integer projectId);
	List<OWIrradianceDto> findByProject(Integer projectId);
	ApiResponse deleteByProjectId(Integer projectId);
}
