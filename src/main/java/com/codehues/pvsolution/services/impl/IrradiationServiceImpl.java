package com.codehues.pvsolution.services.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codehues.pvsolution.entities.Irradiation;
import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.IrradiationDto;
import com.codehues.pvsolution.repositories.IrradiationRepo;
import com.codehues.pvsolution.repositories.ProjectRepo;
import com.codehues.pvsolution.services.IrradiationService;
import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;

@Service
public class IrradiationServiceImpl implements IrradiationService {

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private IrradiationRepo irradiationRepo;

	@Autowired
	private ProjectRepo projectRepo;

	@Override
	public ApiResponse createIrradiation(List<IrradiationDto> irradiationDto, Integer project_id) {
		String msg;
		boolean success;
		Project project = this.projectRepo.findById(project_id)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found", "Project ID: ", project_id));
		int year = irradiationDto.get(0).getYear();
		List<Irradiation> data = this.irradiationRepo.findByProjectAndYear(project, year);
		if (data.size() == 0) {
			for (int i = 0; i < irradiationDto.size(); i++) {
				Irradiation irradiationData = this.modelMapper.map(irradiationDto.get(i), Irradiation.class);
				irradiationData.setProject(project);
				this.irradiationRepo.save(irradiationData);
			}
			msg = new String("Irradiation Data Populated!");
			success =true;
		}else {
			msg = new String("Irradiation Data already Exists!");
			success =false;
		}
		return new ApiResponse(msg,success);
	}

	@Override
	public IrradiationDto updateIrradiation(IrradiationDto irradiationDto, Integer id) {
		Irradiation dataToBeUpdated = this.irradiationRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Irradiation Data Not Found", "ID: ", id));
		dataToBeUpdated.setMonth(irradiationDto.getMonth());
		dataToBeUpdated.setGlob_hor(irradiationDto.getGlob_hor());
		dataToBeUpdated.setGlob_inc(irradiationDto.getGlob_inc());
		Irradiation savedData = this.irradiationRepo.save(dataToBeUpdated);
		return this.modelMapper.map(savedData, IrradiationDto.class);
	}

	@Override
	public List<IrradiationDto> getAllIrradiationData() {
		// TODO Auto-generated method stub
		List<Irradiation> all = this.irradiationRepo.findAll();
		List<IrradiationDto> dtos = all.stream().map(irr -> this.modelMapper.map(irr, IrradiationDto.class))
				.collect(Collectors.toList());
		return dtos;
	}

	@Override
	public List<IrradiationDto> getDataByYear(Integer year) {
		List<Irradiation> irrData = this.irradiationRepo.findByYear(year);
		List<IrradiationDto> irrDto = irrData.stream().map(irr -> this.modelMapper.map(irr, IrradiationDto.class))
				.collect(Collectors.toList());
		return irrDto;
	}

	@Override
	public List<IrradiationDto> getDataByProject(Integer projectId) {
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found", "Project ID: ", projectId));
		List<Irradiation> list = this.irradiationRepo.findByProject(project);
		List<IrradiationDto> irrDto = list.stream().map(item -> this.modelMapper.map(item, IrradiationDto.class))
				.collect(Collectors.toList());
		return irrDto;
	}

}
