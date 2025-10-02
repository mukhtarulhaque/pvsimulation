package com.codehues.pvsolution.services;

import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.IrradiationDto;
import java.util.List;
public interface IrradiationService {
	ApiResponse createIrradiation(List<IrradiationDto> irradiationDto, Integer project_id);
	IrradiationDto updateIrradiation(IrradiationDto irradiationDto, Integer id );
	List<IrradiationDto> getAllIrradiationData();
	List<IrradiationDto> getDataByYear(Integer year);
	List<IrradiationDto> getDataByProject(Integer projectId);
//	List<IrradiationDto> findBy
}
