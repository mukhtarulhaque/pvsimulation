package com.codehues.pvsolution.services.impl;


import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.codehues.pvsolution.entities.OWIrradiance;
import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.OWIrradianceDto;
import com.codehues.pvsolution.repositories.OWIrradianceRepo;
import com.codehues.pvsolution.repositories.ProjectRepo;
import com.codehues.pvsolution.services.OWIrradianceService;
import com.codehues.pvsolution.utils.SolarData;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class OWIrradianceServiceImpl implements OWIrradianceService {
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private OWIrradianceRepo irradianceRepo;
	
	@Autowired
	private ProjectRepo projectRepo;
	
	@Override
	public List<OWIrradianceDto> findByProject(Integer projectId) {
		// TODO Auto-generated method stub
		List<OWIrradiance> owIrrad= this.irradianceRepo.findByProjectId(projectId);
		List<OWIrradianceDto> owIrradDto = owIrrad.stream().map(irr->this.modelMapper.map(irr, OWIrradianceDto.class)).collect(Collectors.toList());
		return owIrradDto;
	}

	@Override
	public ApiResponse createIrradiance(double lat, double lon, String tz, int year, Integer projectId) {
		String msg;
		boolean success;
		List<OWIrradiance> data=null;
		try {
			data = this.irradianceRepo.findByLatAndLon(lat, lon);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(data.size()>0 || data==null) {
			msg = new String("Irradiance Data already Exists!");
			success =false;
			return new ApiResponse(msg,success);
		}
		String latitude = String.valueOf(lat);
		String longitude = String.valueOf(lon);
		String appId = "10a55af351230864965360b82ff41783";
		String[] dates = new String[12];
		String[] results = new String[12];
		for (int i = 0; i < 12; i++) {
			if (i < 9)
				dates[i] = year + "-0" + (i + 1) + "-01";
			else
				dates[i] = year + "-" + (i + 1) + "-01";
		}
		RestTemplate restTemplate = new RestTemplate();
		for (int i = 0; i < 12; i++) {
			String uri = "https://api.openweathermap.org/energy/2.0/solar/interval_data?lat=" + latitude + "&lon="
					+ longitude + "&date=" + dates[i] + "&interval=1d&tz=" + tz + "&appid=" + appId;
			results[i] = restTemplate.getForObject(uri, String.class);
		}

		ObjectMapper mapper = new ObjectMapper();
		SolarData[] solarData = new SolarData[12];
		for (int i = 0; i < 12; i++) {
			try {
				solarData[i] = mapper.readValue(results[i], SolarData.class);
				System.out.println("GHI = "
						+ solarData[i].getIntervals().get(0).getAvg_irradiance().getClear_sky().getGhi() + " DNI= "
						+ solarData[i].getIntervals().get(0).getAvg_irradiance().getClear_sky().getDni() + " DHI= "
						+ solarData[i].getIntervals().get(0).getAvg_irradiance().getClear_sky().getDhi() + "Date= "
						+ solarData[i].getDate());
			} catch (JsonMappingException e) {
				e.printStackTrace();
			} catch (JsonProcessingException e) {
				e.printStackTrace();
			}
		}
		/*
		 * Project project = this.projectRepo.findById(projectId) .orElseThrow(() -> new
		 * ResourceNotFoundException("Project not found", "Project ID: ", projectId));
		 * ProjectDto projectDto = this.modelMapper.map(project, ProjectDto.class);
		 */
//		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//		LocalDate date = LocalDate.parse(solarData[0].getDate(), formatter);
		System.out.println("OK1");
//		int year = date.getYear();
		// List<OWIrradiance> data = this.irradianceRepo.findByProjectAndYear(project,
		// year);
//		List<OWIrradiance> data = this.irradianceRepo.findByLatAndLon(solarData[0].getLat(), solarData[0].getLon());
//		System.out.println("OK 2");
//		System.out.println("SolarData dto length = "+solarData.length);
//		if (data.size() == 0) {
		System.out.println("OK 3");
		OWIrradianceDto irradianceDto = new OWIrradianceDto();
		for (int i = 0; i < 12; i++) {
			irradianceDto.setDHI(solarData[i].getIntervals().get(0).getAvg_irradiance().getClear_sky().getDhi());
			irradianceDto.setDNI(solarData[i].getIntervals().get(0).getAvg_irradiance().getClear_sky().getDni());
			irradianceDto.setGHI(solarData[i].getIntervals().get(0).getAvg_irradiance().getClear_sky().getGhi());
			irradianceDto.setLat(solarData[i].getLat());
			irradianceDto.setLon(solarData[i].getLon());
			LocalDate date = LocalDate.parse(solarData[i].getDate());
	        String monthName = date.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
	        irradianceDto.setMonth(monthName);
//					irradianceDto.setProject(this.modelMapper.map(project, ProjectDto.class));
			irradianceDto.setYear(year);
			irradianceDto.setProjectId(projectId);
			System.out.println("OK " + i);
			OWIrradiance irradianceData = this.modelMapper.map(irradianceDto, OWIrradiance.class);
			this.irradianceRepo.save(irradianceData);
			System.out.println("Data saved for "+(i+1)+" month");
		}
		

		

		msg = new String("Irradiance Data Populated!");
		success = true;
//		}else {
//			msg = new String("Irradiance Data already Exists!");
//			success =false;
//		}
		return new ApiResponse(msg, success);
	}
	@Override
	public ApiResponse deleteByProjectId(Integer projectId) {
		// TODO Auto-generated method stub
		//Project project = this.projectRepo.findById(projectId).orElseThrow(()->new ResourceNotFoundException("Project not found ", "ID ", projectId));
		List<OWIrradiance> owIrrEntity = this.irradianceRepo.findByProjectId(projectId);
		if(owIrrEntity.size()==0||owIrrEntity==null)
			return new ApiResponse("No OW Irradiance Data found with the specified project ID : "+projectId,true);
		for(int i=0;i<owIrrEntity.size();i++) {
			this.irradianceRepo.delete(owIrrEntity.get(i));
		}
		return new ApiResponse("OW Irradiance Data deleted for project with ID : "+projectId,true);
	}

}
