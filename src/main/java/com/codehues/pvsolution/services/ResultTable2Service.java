package com.codehues.pvsolution.services;

import java.util.List;

import com.codehues.pvsolution.payloads.ResultResponse2;
import com.codehues.pvsolution.payloads.ResultTable2Dto;

public interface ResultTable2Service {
	//ResultTable1Dto createEffectiveIrradiation(ResultTable1Dto effIrradiationDto, Integer project_id);
	ResultResponse2 createResultTable2(Integer projectId);
	List<ResultTable2Dto> findByProjectId(Integer projectId);
}