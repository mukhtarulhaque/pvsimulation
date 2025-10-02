package com.codehues.pvsolution.services;

import java.util.List;

import com.codehues.pvsolution.payloads.ResultResponse;
import com.codehues.pvsolution.payloads.ResultTableDto;

public interface ResultTableService {
	//ResultTable1Dto createEffectiveIrradiation(ResultTable1Dto effIrradiationDto, Integer project_id);
	ResultResponse createResultTable(Integer projectId);
	List<ResultTableDto> findByProjectId(Integer projectId);
}
