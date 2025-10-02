package com.codehues.pvsolution.services.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codehues.pvsolution.entities.DesignConfig;
import com.codehues.pvsolution.entities.InverterModule;
import com.codehues.pvsolution.entities.PVModule;
import com.codehues.pvsolution.entities.User;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.DesignConfigDto;
import com.codehues.pvsolution.payloads.InverterModuleDto;
import com.codehues.pvsolution.repositories.DesignConfigRepo;
import com.codehues.pvsolution.repositories.InverterModuleRepo;
import com.codehues.pvsolution.repositories.PVModuleRepo;
import com.codehues.pvsolution.repositories.UserRepo;
import com.codehues.pvsolution.services.DesignConfigService;

@Service
public class DesignConfigServiceImpl implements DesignConfigService {

	@Autowired
	private DesignConfigRepo configRepo;

	@Autowired
	private PVModuleRepo pvModuleRepo;

	@Autowired
	private InverterModuleRepo invRepo;

	@Autowired
	private UserRepo userRepo;

	/*
	 * @Autowired private PVModuleService pvModuleService;
	 * 
	 * @Autowired private InverterModuleService inverterModuleService;
	 */

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public DesignConfigDto createDesign(DesignConfigDto configDto, Integer pvmoduleId, Integer inverterId,
			Integer userId) {
		DesignConfig config = this.modelMapper.map(configDto, DesignConfig.class);
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User", "user ID", userId));
		PVModule pvModule = this.pvModuleRepo.findById(pvmoduleId)
				.orElseThrow(() -> new ResourceNotFoundException("PV Module ", "module ID : ", pvmoduleId));
		InverterModule inverterModule = this.invRepo.findById(inverterId)
				.orElseThrow(() -> new ResourceNotFoundException("Inverter Module ", "inverter ID : ", inverterId));
		InverterModuleDto inverterModuleDto = this.modelMapper.map(inverterModule, InverterModuleDto.class);
		// PVModuleDto pvModuleDto = configDto.getPvModule();
		// InverterModuleDto inverterDto = configDto.getInverter();
		// PVModule pvModule = this.modelMapper.map(pvModuleDto, PVModule.class);
		// InverterModule inverter = this.modelMapper.map(inverterDto,
		// InverterModule.class);

		int noOfInverter = ((int) pvModule.getNominal_STC() * 1000)
				/ (int) (inverterModuleDto.getUnit_nom_power() * inverterModuleDto.getPnomRatio());
		inverterModule.setNo_inverters(noOfInverter);
		int totalPower = noOfInverter * inverterModuleDto.getUnit_nom_power();
		inverterModule.setTotal_power(totalPower);
		int maximumPower = inverterModuleDto.getMax_powerAtGivenTemp() * noOfInverter;
		inverterModule.setMaximumPower(maximumPower);

		this.invRepo.save(inverterModule);
		config.setPvModule(pvModule);
		config.setInverter(inverterModule);
		config.setUser(user);
		DesignConfig savedConfig = this.configRepo.save(config);
		return this.modelMapper.map(savedConfig, DesignConfigDto.class);
	}

	@Override
	public void deleteConfig(Integer designId) {
		DesignConfig design = this.configRepo.findById(designId)
				.orElseThrow(() -> new ResourceNotFoundException("Design Config ", " ID: ", designId));
		this.configRepo.delete(design);
	}

	@Override
	public List<DesignConfigDto> findAllDesign() {
		List<DesignConfig> allDesigns = this.configRepo.findAll();
		List<DesignConfigDto> designs = allDesigns.stream()
				.map(design -> this.modelMapper.map(design, DesignConfigDto.class)).collect(Collectors.toList());
		return designs;
	}

	@Override
	public DesignConfigDto findDesignById(Integer designId) {
		DesignConfig design = this.configRepo.findById(designId)
				.orElseThrow(() -> new ResourceNotFoundException("Design Config ", " ID: ", designId));
		return this.modelMapper.map(design, DesignConfigDto.class);
	}

	@Override
	public List<DesignConfigDto> findAllDesignByUser(Integer userId) {
		User user = this.userRepo.findByUserId(userId);
		List<DesignConfig> designs = this.configRepo.findByUser(user);
		List<DesignConfigDto> designDtos = designs.stream()
				.map(design -> this.modelMapper.map(design, DesignConfigDto.class)).collect(Collectors.toList());
		return designDtos;
	}

}
