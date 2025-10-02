package com.codehues.pvsolution.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codehues.pvsolution.entities.PVModule;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.PVModuleDto;
import com.codehues.pvsolution.repositories.PVModuleRepo;
import com.codehues.pvsolution.services.PVModuleService;

@Service
public class PVModuleServiceImpl implements PVModuleService {

	@Autowired
	private PVModuleRepo pvModuleRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public PVModuleDto createPVModule(PVModuleDto pvModuleDto) {
//		double moduleEfficiencyAtSTC =(pvModuleDto.getPanel_wattage()/1000)*(1/(2.72*1.133));
//		float panelWattageAtMPP = (1+pvModuleDto.getTemp_coecient_of_pmax()*25)*pvModuleDto.getPanel_wattage();
//		float derived_vmpp = pvModuleDto.getPanel_wattage_MPP()/pvModuleDto.getMax_power_current_impp();
//		float derived_impp = pvModuleDto.getPanel_wattage_MPP()/derived_vmpp;
//		pvModuleDto.setModule_efficiency_at_stc(moduleEfficiencyAtSTC);
//		pvModuleDto.setPanel_wattage_MPP(panelWattageAtMPP);
//		pvModuleDto.setDerived_vmpp(derived_vmpp);
//		pvModuleDto.setDerived_impp(derived_impp);
		PVModule pvModule = this.modelMapper.map(pvModuleDto, PVModule.class);
		int noOfModules = pvModule.getModules_in_series()*pvModule.getModules_in_strings();
		pvModule.setNo_modules(noOfModules);
		double calculatedModuleArea = (pvModule.getModule_breadth()*0.001)*(pvModule.getModule_length()*0.001);
		int moduleArea = (int) (noOfModules*calculatedModuleArea);
		pvModule.setModulearea(moduleArea);
		double moduleEfficiency = (((float)pvModule.getUnitNomPower()/1000)/calculatedModuleArea)*100;
		pvModule.setModule_efficiency_at_stc(moduleEfficiency);
		double nominalSTC = (double)(pvModule.getUnitNomPower()*noOfModules)/1000000;
		pvModule.setNominal_STC(nominalSTC);
		// Saving the entity data into the Database
		PVModule savedModule = this.pvModuleRepo.save(pvModule);
		return this.modelMapper.map(savedModule, PVModuleDto.class);
	}

	@Override
	public PVModuleDto updatePvModuleDto(PVModuleDto pvModuleDto, Integer pvModule_id) {
		PVModule pvModule = this.pvModuleRepo.findById(pvModule_id)
				.orElseThrow(() -> new ResourceNotFoundException("PVMOdule ", " pvModule ID: ", pvModule_id));
		
		pvModule.setManufacturer(pvModuleDto.getManufacturer());
		pvModule.setModel(pvModuleDto.getModel());
		pvModule.setType(pvModuleDto.getType());
		pvModule.setPanel_wattage(pvModuleDto.getPanel_wattage());
		pvModule.setVoltage_open_circuit_voc(pvModuleDto.getVoltage_open_circuit_voc());
		pvModule.setCurrent_short_circuit_isc(pvModuleDto.getCurrent_short_circuit_isc());
		pvModule.setMax_power_voltage_vmpp(pvModuleDto.getMax_power_voltage_vmpp());
		pvModule.setMax_power_current_impp(pvModuleDto.getMax_power_current_impp());
		pvModule.setTemp_coecient_of_pmax(pvModuleDto.getTemp_coecient_of_pmax());
		pvModule.setTemp_coecient_of_voc(pvModuleDto.getTemp_coecient_of_voc());
		pvModule.setTemp_coecient_of_isc(pvModuleDto.getTemp_coecient_of_isc());
		pvModule.setModule_length(pvModuleDto.getModule_length());
		pvModule.setModule_breadth(pvModuleDto.getModule_breadth());
		pvModule.setModule_thickness(pvModuleDto.getModule_thickness());
		pvModule.setUnitNomPower(pvModuleDto.getUnitNomPower());
		int noOfModules = pvModule.getModules_in_series()*pvModule.getModules_in_strings();
		pvModule.setNo_modules(noOfModules);
		pvModule.setModules_in_strings(pvModuleDto.getModules_in_strings());
		pvModule.setModules_in_series(pvModuleDto.getModules_in_series());
		double calculatedModuleArea = (pvModule.getModule_breadth()*0.001)*(pvModule.getModule_length()*0.001);
		int moduleArea = (int) (noOfModules*calculatedModuleArea);
		pvModule.setModulearea(moduleArea);
		double moduleEfficiency = (((float)pvModule.getUnitNomPower()/1000)/calculatedModuleArea)*100;
		pvModule.setModule_efficiency_at_stc(moduleEfficiency);
		double nominalSTC = (double)(pvModule.getUnitNomPower()*noOfModules)/1000000;
		pvModule.setNominal_STC(nominalSTC);
		pvModule.setModuleDegradationLoss(pvModuleDto.getModuleDegradationLoss());
		pvModule.setPvLossDueToIrradiance(pvModuleDto.getPvLossDueToIrradiance());
		pvModule.setPvLossDueToTemperature(pvModuleDto.getPvLossDueToTemperature());
		pvModule.setModuleQualityLoss(pvModuleDto.getModuleQualityLoss());
		pvModule.setLightInducedDegradation(pvModuleDto.getLightInducedDegradation());
		pvModule.setMismatchLoss(pvModuleDto.getMismatchLoss());
		pvModule.setMismatchForBackIrradiance(pvModuleDto.getMismatchForBackIrradiance());
		pvModule.setOhmicWiringLoss(pvModuleDto.getOhmicWiringLoss());
		
		this.pvModuleRepo.save(pvModule);
		return this.modelMapper.map(pvModule, PVModuleDto.class);
	}

	@Override
	public PVModuleDto getPVModuleById(Integer pvModule_id) {
		PVModule pvModule = this.pvModuleRepo.findById(pvModule_id)
				.orElseThrow(() -> new ResourceNotFoundException("PVMOdule ", " pvModule ID: ", pvModule_id));
		return this.modelMapper.map(pvModule, PVModuleDto.class);
	}

	@Override
	public List<PVModuleDto> getAllPVModule() {
		List<PVModule> pvModules = this.pvModuleRepo.findAll();
		List<PVModuleDto> pvModulesDto = pvModules.stream()
				.map(pvModule -> this.modelMapper.map(pvModule, PVModuleDto.class)).collect(Collectors.toList());
		return pvModulesDto;
	}

	
	@Override
	public void deletePVModule(Integer pvModule_id) {
		PVModule pvModule = this.pvModuleRepo.findById(pvModule_id)
				.orElseThrow(() -> new ResourceNotFoundException("PVMOdule ", " pvModule ID ", pvModule_id));
		this.pvModuleRepo.delete(pvModule);

	}

	@Override
	public List<PVModuleDto> getAllPV() {
		List<PVModule> pvModules = this.pvModuleRepo.findAll();
		List<PVModuleDto> pvModuleDtos = pvModules.stream().map(pv -> this.modelMapper.map(pv, PVModuleDto.class))
				.collect(Collectors.toList());
		return pvModuleDtos;
	}

	@Override
	public List<PVModuleDto> findPVModuleByManufactuererAndType(String manufacturer, String type) {
		List<PVModule> pvModules = this.pvModuleRepo.findPVModulesByManufacturerAndTypeOrderByManufacturerAsc(manufacturer, type);
		List<PVModuleDto> pvModulesDto = pvModules.stream()
				.map(pvModule -> this.modelMapper.map(pvModule, PVModuleDto.class)).collect(Collectors.toList());
		return pvModulesDto;
	}

	

}
