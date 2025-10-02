package com.codehues.pvsolution.services;


import java.util.List;

import com.codehues.pvsolution.payloads.DesignConfigDto;

public interface DesignConfigService {
	DesignConfigDto createDesign(DesignConfigDto configDto, Integer pvmoduleId, Integer inverterId, Integer userId);
	void deleteConfig(Integer designId);
	List<DesignConfigDto> findAllDesign();
	DesignConfigDto findDesignById(Integer designId);
	List<DesignConfigDto> findAllDesignByUser(Integer userId);
	
}
