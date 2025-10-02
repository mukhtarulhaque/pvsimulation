package com.codehues.pvsolution.services.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codehues.pvsolution.entities.Gti;
import com.codehues.pvsolution.entities.Irradiation;
import com.codehues.pvsolution.entities.OWIrradiance;
import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.ApiResponse;
import com.codehues.pvsolution.payloads.GtiDto;
import com.codehues.pvsolution.payloads.GtiVarDto;
import com.codehues.pvsolution.payloads.IrradiationDto;
import com.codehues.pvsolution.payloads.ProjectDto;
//import com.codehues.pvsolution.payloads.ProjectDto;
import com.codehues.pvsolution.repositories.GtiRepo;
import com.codehues.pvsolution.repositories.OWIrradianceRepo;
import com.codehues.pvsolution.repositories.ProjectRepo;
import com.codehues.pvsolution.services.GtiService;
import com.codehues.pvsolution.utils.ZenithCalculator;

@Service
public class GtiServiceImpl implements GtiService {

	@Autowired
	private OWIrradianceRepo irradianceRepo;
	
	@Autowired
	private GtiRepo gtiRepo;
	
	@Autowired
	private ProjectRepo projectRepo;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public ApiResponse calculateGti(GtiVarDto gtiVars, Double lat, Double lon, Integer projectIdentifier) {
		System.out.println("Tilt Angle = " + gtiVars.getTiltDeg());
		System.out.println("Panel Azimuth = " + gtiVars.getPanelAzimuthDeg());
		System.out.println("Albedo = " + gtiVars.getAlbedo());
		System.out.println("IAM Factor = " + gtiVars.getIamB0());
		System.out.println("Soiling Loss = " + gtiVars.getSoilingLossFrac());
		System.out.println("Shading Loss = " + gtiVars.getShadingLossFrac());
		System.out.println("Other Optical Loss = " + gtiVars.getOtherOpticalLossFrac());
		System.out.println("System Loss = " + gtiVars.getSystemLossFrac());
		System.out.println("Lat = " + lat + " Long = " + lon);
		Map<String, Double> solarZenith = new HashMap<>();
		Map<String, Double> cosTheta = new HashMap<>();
		Map<String, Double> iAMFactor = new HashMap<>();
		Map<String,Double> beam = new HashMap<>();
		Map<String,Double> diffuse = new HashMap<>();
		Map<String,Double> reflected = new HashMap<>();
		Map<String,Double> gti = new HashMap<>();
		Map<String,Double> gtiOptical =  new HashMap<>();
		Map<String,Double> effectiveIrradiance = new HashMap<>();
		List<OWIrradiance> irrData = null;
		Project checkProject = this.projectRepo.findById(projectIdentifier).orElseThrow(()->new ResourceNotFoundException("Project does not exist with the specified ID", " ID: ", projectIdentifier));
		List<Gti> existingProject  = this.gtiRepo.findByProject(checkProject);
		if(existingProject.size()==0)
			System.out.println("OK to proceed");
		else {
			System.out.println("Data already exist for the given project");
			return new ApiResponse("Data already exist for the given project",false);
		}
		try {
			irrData = this.irradianceRepo.findByLatAndLonAndProjectId(lat, lon,projectIdentifier);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (irrData == null || irrData.size() == 0) {
			return new ApiResponse(
					"Irradiance Data does not exist for the given location Lat = " + lat + " and Lon = " + lon + " and project with ID "+projectIdentifier, false);
		}
		if (irrData.size() > 0) {
			int projectId = irrData.get(0).getProjectId();
			Project project = this.projectRepo.findById(projectId).orElseThrow(()->new ResourceNotFoundException("Project not found", "ID", projectId));
			ProjectDto projectDto = this.modelMapper.map(project, ProjectDto.class);
			int year = irrData.get(0).getYear();
			for (int i = 0; i < irrData.size(); i++) {
				Gti gtiData = new Gti();
				String month = irrData.get(i).getMonth();
				Double zenithDegree = ZenithCalculator.calculateZenith(irrData.get(i).getGHI(), irrData.get(i).getDHI(),
						irrData.get(i).getDNI());
				solarZenith.put(month, zenithDegree);
				Double solarAzimuth = getSolarAzimuth(lat, i + 1, zenithDegree);
				Double cosThetaPerMonth = calculateCosTheta(zenithDegree, gtiVars.getTiltDeg(),solarAzimuth, gtiVars.getPanelAzimuthDeg());
				System.out.println("solar azimuth = "+irrData.get(i).getMonth()+" = "+solarAzimuth);
				cosTheta.put(month, cosThetaPerMonth);
				Double iAMFactorValueForMonth = calculateIAM(cosThetaPerMonth, gtiVars.getIamB0());
				iAMFactor.put(month, iAMFactorValueForMonth);
				System.out.println("IAM factor for "+month+" is = "+iAMFactorValueForMonth);
				Double beamPerMonth = calculateBeam(irrData.get(i).getDNI(), cosThetaPerMonth, iAMFactorValueForMonth);
				beam.put(month, beamPerMonth);
				Double diffusePerMonth = calculateDiffuse(irrData.get(i).getDHI(),gtiVars.getTiltDeg());
				diffuse.put(month, diffusePerMonth);
				Double reflectedPerMonth = calculateReflected(irrData.get(i).getGHI(), gtiVars.getAlbedo(), gtiVars.getTiltDeg());
				reflected.put(month, reflectedPerMonth);
				Double gtiPerMonth = beamPerMonth+diffusePerMonth+reflectedPerMonth;
				gti.put(month, gtiPerMonth);
				Double gtiOpticalPerMonth = calculateGtiOptical(gtiPerMonth, gtiVars.getSoilingLossFrac(), gtiVars.getShadingLossFrac(), gtiVars.getOtherOpticalLossFrac());
				gtiOptical.put(month, gtiOpticalPerMonth);
				Double effectiveIrradiancePerMonth = calculateEffectiveIrradiance(gtiOpticalPerMonth, gtiVars.getSystemLossFrac());
				effectiveIrradiance.put(month, effectiveIrradiancePerMonth);
				gtiData.setMonth(month);
				gtiData.setBeam(beamPerMonth);
				gtiData.setCosTheta(cosThetaPerMonth);
				gtiData.setDiffuse(diffusePerMonth);
				gtiData.setIAMFactor(iAMFactorValueForMonth);
				gtiData.setReflected(reflectedPerMonth);
				gtiData.setGhi(irrData.get(i).getGHI());
				gtiData.setDhi(irrData.get(i).getDHI());
				gtiData.setDni(irrData.get(i).getDNI());
				gtiData.setEffectiveIrradiance(effectiveIrradiancePerMonth);
				gtiData.setGti(gtiOpticalPerMonth);
				gtiData.setGtiOptical(gtiOpticalPerMonth);
				gtiData.setSolarAzimuth(solarAzimuth);
				gtiData.setSolarZenithAngleDeg(zenithDegree);
				gtiData.setProject(project);
				gtiData.setYear(year);
				this.gtiRepo.save(gtiData);
			}
			for (Map.Entry<String, Double> entry : solarZenith.entrySet()) {
				System.out.println("Month: " + entry.getKey() + ", Solar Zenith: " + entry.getValue());
			}
			for (Map.Entry<String, Double> entry : cosTheta.entrySet()) {
				System.out.println("Month: " + entry.getKey() + ", Cos Theta: " + entry.getValue());
			}
			for (Map.Entry<String, Double> entry : beam.entrySet()) {
				System.out.println("Month: " + entry.getKey() + ", Beam: " + entry.getValue());
			}
			for (Map.Entry<String, Double> entry : diffuse.entrySet()) {
				System.out.println("Month: " + entry.getKey() + ", Diffuse: " + entry.getValue());
			}
			for (Map.Entry<String, Double> entry : reflected.entrySet()) {
				System.out.println("Month: " + entry.getKey() + ", Reflected: " + entry.getValue());
			}
			for (Map.Entry<String, Double> entry : gti.entrySet()) {
				System.out.println("Month: " + entry.getKey() + ", GTI: " + entry.getValue());
			}
			for (Map.Entry<String, Double> entry : gtiOptical.entrySet()) {
				System.out.println("Month: " + entry.getKey() + ", GTI Optical: " + entry.getValue());
			}
			for (Map.Entry<String, Double> entry : effectiveIrradiance.entrySet()) {
				System.out.println("Month: " + entry.getKey() + ", Effective Irradiance: " + entry.getValue());
			}
			
			return new ApiResponse("Data populated succesfully", true);
		}
		return new ApiResponse("Something went wrong", false);
	}

	public static double calculateCosTheta(double solarZenith, double tiltAngle, double solarAzimuth,
			double panelAzimuth) {
		// Convert degrees to radians
		double e2Rad = Math.toRadians(solarZenith);
		double q2Rad = Math.toRadians(tiltAngle);
		double f2MinusQ3Rad = Math.toRadians(solarAzimuth - panelAzimuth);

		// Perform calculation
		double value = Math.cos(e2Rad) * Math.cos(q2Rad) + Math.sin(e2Rad) * Math.sin(q2Rad) * Math.cos(f2MinusQ3Rad);

		// Apply MAX(0, value)
		return Math.max(0, value);
	}

	public static double getSolarAzimuth(double latitude, int month, double zenithDeg) {
		// Representative day = 15th of month
		int dayOfYear = approximateDayOfYear(month, 15);

		// Declination (radians)
		double declinationRad = Math.toRadians(23.45 * Math.sin(Math.toRadians((360.0 / 365.0) * (284 + dayOfYear))));

		double phi = Math.toRadians(latitude);
		double Z = Math.toRadians(zenithDeg);

		// Hour angle calculation
		double cosZ = Math.cos(Z);
		double denom = Math.cos(phi) * Math.cos(declinationRad);
		if (Math.abs(denom) < 1e-8) {
			throw new IllegalArgumentException("Unstable geometry for month " + month);
		}

		double cosW = (cosZ - Math.sin(phi) * Math.sin(declinationRad)) / denom;
		if (cosW < -1 || cosW > 1) {
			throw new IllegalArgumentException("Invalid geometry for month " + month);
		}

		double w = Math.acos(Math.max(-1, Math.min(1, cosW))); // radians, afternoon choice

		// Azimuth calculation
		double sinA = (Math.cos(declinationRad) * Math.sin(w)) / Math.sin(Z);
		double cosA = (Math.sin(declinationRad) * Math.cos(phi)
				- Math.cos(declinationRad) * Math.cos(w) * Math.sin(phi)) / Math.sin(Z);

		double A = Math.atan2(sinA, cosA); // radians
		return (Math.toDegrees(A) + 360) % 360;
	}

	private static int approximateDayOfYear(int month, int day) {
		int[] daysBeforeMonth = { 0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334 };
		return daysBeforeMonth[month - 1] + day;
	}
	public static double calculateIAM(double cosTheta, double iamFactor) {
        if (cosTheta > 0) {
            return Math.max(0, 1 - iamFactor * (1 / cosTheta - 1));
        } else {
            return 0;
        }
    }
	public static double calculateBeam(double dni,double cosTheta,double iAm) {
		return dni*cosTheta*iAm;
	}
	public static double calculateDiffuse(double dhi,double tiltDegree) {
		double tiltRad = Math.toRadians(tiltDegree);
		double diffuse = dhi*(1+Math.cos(tiltRad))/2;
		return diffuse;
	}
	public static double calculateReflected(double ghi,double albedo,double tilt) {
		double tiltRad = Math.toRadians(tilt);
		return ghi*albedo*(1-Math.cos(tiltRad))/2;
	}
	public static double calculateGtiOptical(double gti,double soilingLoss,double shadingLoss,double otherOpticalLoss) {
		return gti*(1-soilingLoss)*(1-shadingLoss)*(1-otherOpticalLoss);
	}
	public static double calculateEffectiveIrradiance(double gtiOptical,double systemLoss) {
		return gtiOptical*(1-systemLoss);
	}

	@Override
	public Double getTotalEffectiveIrradianceByProjectId(Integer projectId) {
		// TODO Auto-generated method stub
		Project project = this.projectRepo.findById(projectId).orElseThrow(()->new ResourceNotFoundException("Project not found : ", "ID ", projectId));
		List<Gti> gtiData = this.gtiRepo.findByProject(project);
		double totalEffectiveIrradiance=0.0;
		for(int i=0;i<gtiData.size();i++) {
			totalEffectiveIrradiance+=gtiData.get(i).getEffectiveIrradiance();
		}
		return totalEffectiveIrradiance;
	}

	@Override
	public ApiResponse deleteByProject(Integer projectId) {
		// TODO Auto-generated method stub
		Project project = this.projectRepo.findById(projectId).orElseThrow(()->new ResourceNotFoundException("Project not found ", "ID ", projectId));
		List<Gti> gtiEntity = this.gtiRepo.findByProject(project);
		for(int i=0;i<gtiEntity.size();i++) {
			this.gtiRepo.delete(gtiEntity.get(i));
		}
		return new ApiResponse("Data deleted for project with ID : "+projectId,true);
	}

	@Override
	public List<GtiDto> findByProject(Integer projectId) {
		// TODO Auto-generated method stub
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found", "Project ID: ", projectId));
		List<Gti> list = this.gtiRepo.findByProject(project);
		List<GtiDto> gtiDto = list.stream().map(item -> this.modelMapper.map(item, GtiDto.class))
				.collect(Collectors.toList());
		return gtiDto;
	}
}
