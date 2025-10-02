package com.codehues.pvsolution.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codehues.pvsolution.entities.AmbientTemperature;
import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.AmbientTemperatureDto;
import com.codehues.pvsolution.repositories.AmbientTemperatureRepo;
import com.codehues.pvsolution.repositories.ProjectRepo;
import com.codehues.pvsolution.services.AmbientTemperatureService;

@Service
public class AmbientTemperatureServiceImpl implements AmbientTemperatureService {

	@Autowired
	private ProjectRepo projectRepo;
	@Autowired
	private AmbientTemperatureRepo ambientTemperatureRepo;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public AmbientTemperatureDto createAmbientTemp(AmbientTemperatureDto ambientTemperatureDto, Integer projectId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AmbientTemperatureDto updateAmbientTemp(AmbientTemperatureDto ambientTemperatureDto, Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AmbientTemperatureDto> getDataByYear(Integer year) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<AmbientTemperatureDto> getDataByProject(Integer projectId) {
		// TODO Auto-generated method stub
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found", " :ID", projectId));
		List<AmbientTemperature> list = this.ambientTemperatureRepo.findByProject(project);
		List<AmbientTemperatureDto> dto = list.stream()
				.map(item -> this.modelMapper.map(item, AmbientTemperatureDto.class)).collect(Collectors.toList());
		return dto;
	}

}
