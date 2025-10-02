package com.codehues.pvsolution.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codehues.pvsolution.entities.GlobalIrradiation;
import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.GlobalIrradiationDto;
import com.codehues.pvsolution.payloads.IrradiationDto;
import com.codehues.pvsolution.repositories.GlobalIrradiationRepo;
import com.codehues.pvsolution.repositories.ProjectRepo;
import com.codehues.pvsolution.services.GlobalIrradiationService;
import com.codehues.pvsolution.services.IrradiationService;

@Service
public class GlobalIrradiationServiceImpl implements GlobalIrradiationService {

	@Autowired
	private ProjectRepo projectRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private IrradiationService irradiationService;

	@Autowired
	private GlobalIrradiationRepo globalIrradiationRepo;

	@Override
	public List<GlobalIrradiationDto> getAllGlobalIrradiation(Integer project_id) {
		Project project = this.projectRepo.findById(project_id)
				.orElseThrow(() -> new ResourceNotFoundException("Project ", "with ID : ", project_id));
		List<GlobalIrradiation> gi = this.globalIrradiationRepo.findByProject(project);
		List<GlobalIrradiationDto> dtos = gi.stream()
				.map(global_ir -> this.modelMapper.map(global_ir, GlobalIrradiationDto.class))
				.collect(Collectors.toList());
		return dtos;
	}

	@Override
	public ApiResponse createGlobalIrradiation(GlobalIrradiationDto globalIrradiationDto, Integer projectId) {
		String msg;
		boolean success;
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found", "Project ID: ", projectId));
		//ProjectDto projectDto = this.modelMapper.map(project, ProjectDto.class);
		int year=project.getYear();
		List<IrradiationDto> irrDtos = this.irradiationService.getDataByProject(projectId);
		System.out.println(irrDtos.size());
		double sum = 0;
		for (int i = 0; i < irrDtos.size(); i++) {
				System.out.println("Irradiation Data = " + irrDtos.get(i).getGlob_hor());
				sum =sum+ irrDtos.get(i).getGlob_hor();
		}
		System.out.println(sum);
		List<GlobalIrradiation> existingGlobalIrradiationDto = this.globalIrradiationRepo.findByProject(project);
		if(existingGlobalIrradiationDto.size()==0) {
			GlobalIrradiation globIrradiationData = this.modelMapper.map(globalIrradiationDto, GlobalIrradiation.class);
			globIrradiationData.setYear(year);
			globIrradiationData.setGlobalHorIrradiation(sum);
			globIrradiationData.setProject(project);
			Double effectiveIrradiation = (sum * (globalIrradiationDto.getGlobalIncident()/100)
					* (globalIrradiationDto.getIrradianceLoss()/100) * (globalIrradiationDto.getIam_factor()/100)
					* (globalIrradiationDto.getSoilingLoss()/100) * (globalIrradiationDto.getGroundReflection()/100));
			globIrradiationData.setEffectiveIrradiation(effectiveIrradiation);
			this.globalIrradiationRepo.save(globIrradiationData);
			msg = new String("Global Irradiation Data Populated!");
			success =true;
		}else {
			msg = new String("Global Irradiation Data Already Exist!");
			success =false;
		}
			
		// ReportGenerator reportGenerator = new ReportGenerator(projectDto, irrDtos);
		// setIntermediateValues(reportGenerator.getReport());
		/*try {
			GlobalIrradiation existingGlobalIrradiationDto = this.globalIrradiationRepo.findByProjectAndYear(project, project.getYear());
			System.out.println("existingGlobalIrradiationDto ID"+existingGlobalIrradiationDto.getId());
			if(existingGlobalIrradiationDto!=null) {
				msg = new String("Global Irradiation Data Already Exist!");
				success =false;
				return new ApiResponse(msg,success);
			}
			
		}catch(Exception e) {
			GlobalIrradiation globIrradiationData = this.modelMapper.map(globalIrradiationDto, GlobalIrradiation.class);
			globIrradiationData.setYear(year);
			globIrradiationData.setGlobalHorIrradiation(sum);
			globIrradiationData.setProject(project);
			Double effectiveIrradiation = (sum * (globalIrradiationDto.getGlobalIncident()/100)
					* (globalIrradiationDto.getIrradianceLoss()/100) * (globalIrradiationDto.getIam_factor()/100)
					* (globalIrradiationDto.getSoilingLoss()/100) * (globalIrradiationDto.getGroundReflection()/100));
			globIrradiationData.setEffectiveIrradiation(effectiveIrradiation);
			GlobalIrradiation savedData = this.globalIrradiationRepo.save(globIrradiationData);
			msg = new String("Global Irradiation Data Populated!");
			success =true;
			return new ApiResponse(msg,success);
		}*/
		return new ApiResponse(msg,success);
	}


	@Override
	public GlobalIrradiationDto getGlobalIrradiationByProjectAndYear(Integer projectId, Integer year) {
		Project project = this.projectRepo.findById(projectId).orElseThrow(() -> new ResourceNotFoundException("Project ", " Project ID ", projectId));
		GlobalIrradiation globIrr = this.globalIrradiationRepo.findByProjectAndYear(project, year);
		GlobalIrradiationDto dto = this.modelMapper.map(globIrr, GlobalIrradiationDto.class);
		return dto;
	}

	

}
