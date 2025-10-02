package com.codehues.pvsolution.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codehues.pvsolution.entities.InverterModule;
import com.codehues.pvsolution.entities.PVModule;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.InverterModuleDto;
import com.codehues.pvsolution.repositories.InverterModuleRepo;
import com.codehues.pvsolution.repositories.PVModuleRepo;
import com.codehues.pvsolution.services.InverterModuleService;

@Service
public class InverterModuleServiceImpl implements InverterModuleService {

	@Autowired
	private InverterModuleRepo inverterRepo;

	@Autowired
	private PVModuleRepo pvModuleRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public InverterModuleDto createInverter(InverterModuleDto inverterModuleDto) {
		/*
		 * PVModule pvModule = this.pvModuleRepo.findById(pvModuleId) .orElseThrow(() ->
		 * new ResourceNotFoundException("PV Module not found", " : ID ", pvModuleId));
		 */
		InverterModule inverterModule = this.modelMapper.map(inverterModuleDto, InverterModule.class);
		/*
		 * int noOfInverter = ((int) pvModule.getNominal_STC() * 1000) / (int)
		 * (inverterModuleDto.getUnit_nom_power() * inverterModuleDto.getPnomRatio());
		 * inverterModule.setNo_inverters(noOfInverter); int totalPower = noOfInverter *
		 * inverterModuleDto.getUnit_nom_power();
		 * inverterModule.setTotal_power(totalPower); int maximumPower =
		 * inverterModuleDto.getMax_powerAtGivenTemp() * noOfInverter;
		 * inverterModule.setMaximumPower(maximumPower);
		 */
		InverterModule savedInverter = this.inverterRepo.save(inverterModule);
		return this.modelMapper.map(savedInverter, InverterModuleDto.class);
	}

	@Override
	public InverterModuleDto getInverterById(Integer inverterId) {
		InverterModule inverter = this.inverterRepo.findById(inverterId)
				.orElseThrow(() -> new ResourceNotFoundException("Inverter ", " inverter ID ", inverterId));
		return this.modelMapper.map(inverter, InverterModuleDto.class);
	}

	@Override
	public InverterModuleDto updateInverterWithPVModule(InverterModuleDto inverterModuleDto, Integer inverterModuleId,
			Integer pvmoduleId) {
		InverterModule inverter = this.inverterRepo.findById(inverterModuleId)
				.orElseThrow(() -> new ResourceNotFoundException("Inverter ", " inverter ID ", inverterModuleId));
		PVModule pvModule = this.pvModuleRepo.findById(pvmoduleId)
				.orElseThrow(() -> new ResourceNotFoundException("PV Module not found", " : ID ", pvmoduleId));
		int noOfInverter = ((int) pvModule.getNominal_STC() * 1000)
				/ (int) (inverterModuleDto.getUnit_nom_power() * inverterModuleDto.getPnomRatio());
		int totalPower = noOfInverter * inverterModuleDto.getUnit_nom_power();
		int maximumPower = inverterModuleDto.getMax_powerAtGivenTemp() * noOfInverter;
		inverter.setType(inverterModuleDto.getType());
		inverter.setManufacturer(inverterModuleDto.getManufacturer());
		inverter.setModel(inverterModuleDto.getModel());
		inverter.setMax_pv_input_voltage(inverterModuleDto.getMax_pv_input_voltage());
		inverter.setMin_pv_input_voltage(inverterModuleDto.getMin_pv_input_voltage());
		inverter.setNominal_pv_input_voltage(inverterModuleDto.getNominal_pv_input_voltage());
		inverter.setMpp_volatge_range_start(inverterModuleDto.getMpp_volatge_range_start());
		inverter.setMpp_volatge_range_end(inverterModuleDto.getMpp_volatge_range_end());
		inverter.setMpp_volatge_range_nominal_power_start(inverterModuleDto.getMpp_volatge_range_nominal_power_start());
		inverter.setMpp_volatge_range_nominal_power_end(inverterModuleDto.getMpp_volatge_range_nominal_power_end());
		inverter.setNo_mpp_inputs(inverterModuleDto.getNo_mpp_inputs());
		inverter.setMax_no_input_connector(inverterModuleDto.getMax_no_input_connector());
		inverter.setMax_pv_input_current(inverterModuleDto.getMax_pv_input_current());
		inverter.setMax_dc_isc(inverterModuleDto.getMax_dc_isc());
		inverter.setAc_op_power(inverterModuleDto.getAc_op_power());
		inverter.setMax_ac_op_current(inverterModuleDto.getMax_ac_op_current());
		inverter.setAc_voltage_range_start(inverterModuleDto.getAc_voltage_range_start());
		inverter.setAc_voltage_range_end(inverterModuleDto.getAc_voltage_range_end());
		inverter.setUnit_nom_power(inverterModuleDto.getUnit_nom_power());
		inverter.setNo_inverters(noOfInverter);
		inverter.setTotal_power(totalPower);
		inverter.setMax_powerAtGivenTemp(inverterModuleDto.getMax_powerAtGivenTemp());
		inverter.setMaximumPower(maximumPower);
		inverter.setPnomRatio(inverterModuleDto.getPnomRatio());
		inverter.setInverterLossDuringOperation(inverterModuleDto.getInverterLossDuringOperation());
		inverter.setInverterLossOverNominalInverterPower(inverterModuleDto.getInverterLossOverNominalInverterPower());
		inverter.setInverterLossDueToMaxInputCurrent(inverterModuleDto.getInverterLossDueToMaxInputCurrent());
		inverter.setInverterLossOverNominalInverterVoltage(inverterModuleDto.getInverterLossOverNominalInverterVoltage());
		inverter.setInverterLossDueToPowerThreshold(inverterModuleDto.getInverterLossDueToPowerThreshold());
		inverter.setInverterLossDueToVoltageThreshold(inverterModuleDto.getInverterLossDueToVoltageThreshold());
		inverter.setNightConsumption(inverterModuleDto.getNightConsumption());
		inverter.setAuxiliaries(inverterModuleDto.getAuxiliaries());
		inverter.setAcOhmicLoss(inverterModuleDto.getAcOhmicLoss());
		inverter.setMediumVoltageTransfoLoss(inverterModuleDto.getMediumVoltageTransfoLoss());
		inverter.setMvLineOhmicLoss(inverterModuleDto.getMvLineOhmicLoss());
		inverter.setHighVoltageTransfoLoss(inverterModuleDto.getHighVoltageTransfoLoss());
		inverter.setHvLineOhmicLoss(inverterModuleDto.getHvLineOhmicLoss());
		inverter.setSystemUnavailability(inverterModuleDto.getSystemUnavailability());
		inverter.setUnusedEnergy(inverterModuleDto.getUnusedEnergy());
		this.inverterRepo.save(inverter);
		return this.modelMapper.map(inverter, InverterModuleDto.class);
	}

	@Override
	public List<InverterModuleDto> findAllInverterModules() {
		List<InverterModule> inverters = this.inverterRepo.findAll();
		List<InverterModuleDto> inverterDtos = inverters.stream()
				.map(inverter -> this.modelMapper.map(inverter, InverterModuleDto.class)).collect(Collectors.toList());
		return inverterDtos;
	}

	@Override
	public void deleteInverterModule(Integer inverterId) {
		InverterModule inverterModule = this.inverterRepo.findById(inverterId)
				.orElseThrow(() -> new ResourceNotFoundException("Inverters ", " ID : ", inverterId));
		this.inverterRepo.delete(inverterModule);
	}

	@Override
	public InverterModuleDto updateInverter(InverterModuleDto inverterModuleDto,Integer inverterModuleId) {
		// TODO Auto-generated method stub
		InverterModule inverter = this.inverterRepo.findById(inverterModuleId)
				.orElseThrow(() -> new ResourceNotFoundException("Inverter ", " inverter ID ", inverterModuleId));
		inverter.setType(inverterModuleDto.getType());
		inverter.setManufacturer(inverterModuleDto.getManufacturer());
		inverter.setModel(inverterModuleDto.getModel());
		inverter.setMax_pv_input_voltage(inverterModuleDto.getMax_pv_input_voltage());
		inverter.setMin_pv_input_voltage(inverterModuleDto.getMin_pv_input_voltage());
		inverter.setNominal_pv_input_voltage(inverterModuleDto.getNominal_pv_input_voltage());
		inverter.setMpp_volatge_range_start(inverterModuleDto.getMpp_volatge_range_start());
		inverter.setMpp_volatge_range_end(inverterModuleDto.getMpp_volatge_range_end());
		inverter.setMpp_volatge_range_nominal_power_start(inverterModuleDto.getMpp_volatge_range_nominal_power_start());
		inverter.setMpp_volatge_range_nominal_power_end(inverterModuleDto.getMpp_volatge_range_nominal_power_end());
		inverter.setNo_mpp_inputs(inverterModuleDto.getNo_mpp_inputs());
		inverter.setMax_no_input_connector(inverterModuleDto.getMax_no_input_connector());
		inverter.setMax_pv_input_current(inverterModuleDto.getMax_pv_input_current());
		inverter.setMax_dc_isc(inverterModuleDto.getMax_dc_isc());
		inverter.setAc_op_power(inverterModuleDto.getAc_op_power());
		inverter.setMax_ac_op_current(inverterModuleDto.getMax_ac_op_current());
		inverter.setAc_voltage_range_start(inverterModuleDto.getAc_voltage_range_start());
		inverter.setAc_voltage_range_end(inverterModuleDto.getAc_voltage_range_end());
		inverter.setUnit_nom_power(inverterModuleDto.getUnit_nom_power());
		inverter.setMax_powerAtGivenTemp(inverterModuleDto.getMax_powerAtGivenTemp());
		inverter.setPnomRatio(inverterModuleDto.getPnomRatio());
		inverter.setInverterLossDuringOperation(inverterModuleDto.getInverterLossDuringOperation());
		inverter.setInverterLossOverNominalInverterPower(inverterModuleDto.getInverterLossOverNominalInverterPower());
		inverter.setInverterLossDueToMaxInputCurrent(inverterModuleDto.getInverterLossDueToMaxInputCurrent());
		inverter.setInverterLossOverNominalInverterVoltage(inverterModuleDto.getInverterLossOverNominalInverterVoltage());
		inverter.setInverterLossDueToPowerThreshold(inverterModuleDto.getInverterLossDueToPowerThreshold());
		inverter.setInverterLossDueToVoltageThreshold(inverterModuleDto.getInverterLossDueToVoltageThreshold());
		inverter.setNightConsumption(inverterModuleDto.getNightConsumption());
		inverter.setAuxiliaries(inverterModuleDto.getAuxiliaries());
		inverter.setAcOhmicLoss(inverterModuleDto.getAcOhmicLoss());
		inverter.setMediumVoltageTransfoLoss(inverterModuleDto.getMediumVoltageTransfoLoss());
		inverter.setMvLineOhmicLoss(inverterModuleDto.getMvLineOhmicLoss());
		inverter.setHighVoltageTransfoLoss(inverterModuleDto.getHighVoltageTransfoLoss());
		inverter.setHvLineOhmicLoss(inverterModuleDto.getHvLineOhmicLoss());
		inverter.setSystemUnavailability(inverterModuleDto.getSystemUnavailability());
		inverter.setUnusedEnergy(inverterModuleDto.getUnusedEnergy());
		this.inverterRepo.save(inverter);
		return this.modelMapper.map(inverter, InverterModuleDto.class);
	}
}
