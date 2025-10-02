package com.codehues.pvsolution.services.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codehues.pvsolution.entities.ResultTable;
import com.codehues.pvsolution.entities.InverterModule;
import com.codehues.pvsolution.entities.PVModule;
import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.GlobalIrradiationDto;
import com.codehues.pvsolution.payloads.IrradiationDto;
import com.codehues.pvsolution.payloads.ProjectDto;
import com.codehues.pvsolution.payloads.ResultResponse;
import com.codehues.pvsolution.payloads.ResultTableDto;
import com.codehues.pvsolution.repositories.ResultTableRepo;
import com.codehues.pvsolution.repositories.ProjectRepo;
import com.codehues.pvsolution.services.GlobalIrradiationService;
import com.codehues.pvsolution.services.IrradiationService;
import com.codehues.pvsolution.services.ResultTableService;
import com.codehues.pvsolution.utils.DaysInMonthCalculator;
import com.codehues.pvsolution.utils.YearAndMonth;

@Service
public class ResultTableServiceImpl implements ResultTableService {

	@Autowired
	private ProjectRepo projectRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private IrradiationService irradiationService;

	@Autowired
	private GlobalIrradiationService globalIrradiationService;

	@Autowired
	private YearAndMonth yearAndMonth;

	@Autowired
	private ResultTableRepo resultTable1Repo;

	private List<ResultTable> eff;

	private Integer year;
	
	@Override
	public List<ResultTableDto> findByProjectId(Integer projectId) {
		// TODO Auto-generated method stub
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found", ":ID ", projectId));
		List<ResultTable> eff = this.resultTable1Repo.findByProject(project);
		List<ResultTableDto> dto = eff.stream()
				.map(item -> this.modelMapper.map(item, ResultTableDto.class)).collect(Collectors.toList());
		/*
		 * BigDecimal bd; for(int i=0;i<dto.size();i++) { bd = new
		 * BigDecimal(eff.get(i).getGlobalEffIrradiance()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setGlobalEffIrradiance(bd); bd = new
		 * BigDecimal(eff.get(i).getArrNomEnrgy_MWh()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setArrNomEnrgy_MWh(bd); bd = new
		 * BigDecimal(eff.get(i).getArrNomEnrgy_kWh_kWp_perMonth()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setArrNomEnrgy_kWh_kWp_perMonth(bd); bd =
		 * new BigDecimal(eff.get(i).getArrNomEnrgy_kWh_kWp_perDay()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setArrNomEnrgy_kWh_kWp_perDay(bd); bd = new
		 * BigDecimal(eff.get(i).getEnergyAtMPPTMWh()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setEnergyAtMPPTMWh(bd); bd = new
		 * BigDecimal(eff.get(i).getEnergyAtMPPTPerMonth()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setEnergyAtMPPTPerMonth(bd); bd = new
		 * BigDecimal(eff.get(i).getEnergyAtMPPTPerDay()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setEnergyAtMPPTPerDay(bd); bd = new
		 * BigDecimal(eff.get(i).getAvailableEnergyAtInverterOutputMWh()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setAvailableEnergyAtInverterOutputMWh(bd);
		 * bd = new
		 * BigDecimal(eff.get(i).getAvailableEnergyAtInverterOutputPerMonth()).setScale(
		 * 2, RoundingMode.HALF_UP);
		 * dto.get(i).setAvailableEnergyAtInverterOutputPerMonth(bd); bd = new
		 * BigDecimal(eff.get(i).getAvailableEnergyAtInverterOutputPerDay()).setScale(2,
		 * RoundingMode.HALF_UP);
		 * dto.get(i).setAvailableEnergyAtInverterOutputPerDay(bd); bd = new
		 * BigDecimal(eff.get(i).getEGridMWh()).setScale(2, RoundingMode.HALF_UP);
		 * dto.get(i).setEGridMWh(bd); bd = new
		 * BigDecimal(eff.get(i).getEGridPerMonth()).setScale(2, RoundingMode.HALF_UP);
		 * dto.get(i).setEGridPerMonth(bd); bd = new
		 * BigDecimal(eff.get(i).getEGridPerDay()).setScale(2, RoundingMode.HALF_UP);
		 * dto.get(i).setEGridPerDay(bd); bd = new
		 * BigDecimal(eff.get(i).getProducedUsefulEnergy()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setProducedUsefulEnergy(bd); bd = new
		 * BigDecimal(eff.get(i).getSystemLoss()).setScale(2, RoundingMode.HALF_UP);
		 * dto.get(i).setSystemLoss(bd); bd = new
		 * BigDecimal(eff.get(i).getCollectionLoss()).setScale(2, RoundingMode.HALF_UP);
		 * dto.get(i).setCollectionLoss(bd); bd = new
		 * BigDecimal(eff.get(i).getPerformanceRatio()).setScale(2,
		 * RoundingMode.HALF_UP); dto.get(i).setPerformanceRatio(bd); }
		 */
		return dto;
	}
	
	@Override
	public ResultResponse createResultTable(Integer projectId) {
		// TODO Auto-generated method stub
		eff = new ArrayList<ResultTable>();
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found", ":ID:", projectId));
		ProjectDto projectDto = this.modelMapper.map(project, ProjectDto.class);
		List<IrradiationDto> irrDtos = this.irradiationService.getDataByProject(projectId);
		year = irrDtos.get(0).getYear();
		List<ResultTable> data = this.resultTable1Repo.findByProject(project);
//		List<ResultTable1Dto> res = TestClass.findResultByProject(projectRepo, modelMapper, effectiveIrradiationRepo, projectId);
		System.out.println("dto size = = " + data.size());
		if (data.size() == 0) {
			List<ResultTableDto> resultSet = createEntriesForResultTable1(project, irrDtos);
		}
		else {
			List<ResultTableDto> blank =  new ArrayList<ResultTableDto>();
			return new ResultResponse(blank,"Result Table for Project ID: "+projectId+" is already exists!");
		}
		List<ResultTableDto> results = eff.stream().map(item->this.modelMapper.map(item, ResultTableDto.class)).collect(Collectors.toList());
		
		return new ResultResponse(results,"Result Table in the Database Has been created successfully");
	}
	private List<ResultTableDto> createEntriesForResultTable1(Project project, List<IrradiationDto> irrDtos) {
		// TODO Auto-generated method stub
		System.out.println("FROM createEntriesForResultTable1 METHOD!!!");
		GlobalIrradiationDto globIrrDto = this.globalIrradiationService
				.getGlobalIrradiationByProjectAndYear(project.getProjectId(), year);
		for (int i = 0; i < irrDtos.size(); i++) {
			ResultTable objResultTable1 = new ResultTable();
			Double glob_hor = irrDtos.get(i).getGlob_hor();
			String month = irrDtos.get(i).getMonth();
			int year = irrDtos.get(i).getYear();
			double globEffIrr = glob_hor * (globIrrDto.getGlobalIncident() / 100)
					* (globIrrDto.getIrradianceLoss() / 100) * (globIrrDto.getIam_factor() / 100)
					* (globIrrDto.getSoilingLoss() / 100) * (globIrrDto.getGroundReflection() / 100);
			objResultTable1.setGlobalEffIrradiance(new BigDecimal(globEffIrr).setScale(2,RoundingMode.HALF_UP));
			objResultTable1.setMonth(month);
			objResultTable1.setYear(year);
			objResultTable1.setProject(project);
			double moduleEfficiencyAtSTC = project.getDesignConfig().getPvModule().getModule_efficiency_at_stc() / 100;
			int moduleArea = project.getDesignConfig().getPvModule().getModulearea();
			double arrNominalEnergyInMWh = (float) ((globEffIrr * moduleEfficiencyAtSTC * moduleArea) / 1000);
			objResultTable1.setArrNomEnrgy_MWh(new BigDecimal(arrNominalEnergyInMWh).setScale(2,RoundingMode.HALF_UP));
			double installedSolarPlantCapacityMWp = project.getDesignConfig().getPvModule().getNominal_STC();
			double arrNomEnrgy_kWh_kWp_perMonth = arrNominalEnergyInMWh / installedSolarPlantCapacityMWp;
			objResultTable1.setArrNomEnrgy_kWh_kWp_perMonth(new BigDecimal(arrNomEnrgy_kWh_kWp_perMonth).setScale(2,RoundingMode.HALF_UP));
			int indexOfMonth = this.yearAndMonth.getIndex(month);
			double arrNomEnrgy_kWh_kWp_perDay = arrNomEnrgy_kWh_kWp_perMonth
					/ (DaysInMonthCalculator.getNumberOfDaysInMonth(year, indexOfMonth));
			objResultTable1.setArrNomEnrgy_kWh_kWp_perDay(new BigDecimal(arrNomEnrgy_kWh_kWp_perDay).setScale(2,RoundingMode.HALF_UP));
			/* calculating EnergyAtMPPTMWh and saving into the table ResultTable1 */
			PVModule pvmodule = project.getDesignConfig().getPvModule();
			Double energyMWhValue = arrNominalEnergyInMWh * pvmodule.getModuleDegradationLoss()
					* pvmodule.getPvLossDueToIrradiance() * pvmodule.getPvLossDueToTemperature()
					* pvmodule.getModuleQualityLoss() * pvmodule.getLightInducedDegradation()
					* pvmodule.getMismatchForBackIrradiance() * pvmodule.getMismatchForBackIrradiance()
					* pvmodule.getOhmicWiringLoss();
			objResultTable1.setEnergyAtMPPTMWh(new BigDecimal(energyMWhValue).setScale(2,RoundingMode.HALF_UP));
			Double energyAtMPPTMWhPerMonth = energyMWhValue / installedSolarPlantCapacityMWp;
			objResultTable1.setEnergyAtMPPTPerMonth(new BigDecimal(energyAtMPPTMWhPerMonth).setScale(2,RoundingMode.HALF_UP));
			Double energyAtMPPTMWhPerDay = energyAtMPPTMWhPerMonth
					/ (DaysInMonthCalculator.getNumberOfDaysInMonth(year, indexOfMonth));
			objResultTable1.setEnergyAtMPPTPerDay(new BigDecimal(energyAtMPPTMWhPerDay).setScale(2,RoundingMode.HALF_UP));
			/* END OF calculating EnergyAtMPPTMWh */
			/*
			 * calculating Available Energy at Inverter Output and saving into the table
			 * ResultTable1
			 */
			InverterModule inverter = project.getDesignConfig().getInverter();
			Double availableEnergyAtInverterOutputMWh = energyMWhValue * inverter.getInverterLossDuringOperation()
					* inverter.getInverterLossOverNominalInverterPower()
					* inverter.getInverterLossDueToMaxInputCurrent()
					* inverter.getInverterLossOverNominalInverterVoltage()
					* inverter.getInverterLossDueToPowerThreshold() * inverter.getInverterLossDueToVoltageThreshold()
					* inverter.getNightConsumption();
			objResultTable1.setAvailableEnergyAtInverterOutputMWh(new BigDecimal(availableEnergyAtInverterOutputMWh).setScale(2,RoundingMode.HALF_UP));
			Double availableEnergyAtInverterOutputPerMonth = availableEnergyAtInverterOutputMWh
					/ installedSolarPlantCapacityMWp;
			objResultTable1.setAvailableEnergyAtInverterOutputPerMonth(new BigDecimal(availableEnergyAtInverterOutputPerMonth).setScale(2,RoundingMode.HALF_UP));
			Double availableEnergyAtInverterOutputPerDay = availableEnergyAtInverterOutputPerMonth
					/ (DaysInMonthCalculator.getNumberOfDaysInMonth(year, indexOfMonth));
			objResultTable1.setAvailableEnergyAtInverterOutputPerDay(new BigDecimal(availableEnergyAtInverterOutputPerDay).setScale(2,RoundingMode.HALF_UP));
			/* END OF calculating Available Energy at Inverter Output */
			/* calculating E_ Grid (MWh) and saving into the table ResultTable1 */
			Double eGridMWh = availableEnergyAtInverterOutputMWh * inverter.getAuxiliaries() * inverter.getAcOhmicLoss()
					* inverter.getMediumVoltageTransfoLoss() * inverter.getMvLineOhmicLoss()
					* inverter.getHighVoltageTransfoLoss() * inverter.getHvLineOhmicLoss()
					* inverter.getSystemUnavailability() * inverter.getUnusedEnergy();
			objResultTable1.setEGridMWh(new BigDecimal(eGridMWh).setScale(2,RoundingMode.HALF_UP));
			Double eGridPerMonth = eGridMWh / installedSolarPlantCapacityMWp;
			objResultTable1.setEGridPerMonth(new BigDecimal(eGridPerMonth).setScale(2,RoundingMode.HALF_UP));
			Double eGridPerDay = eGridPerMonth / (DaysInMonthCalculator.getNumberOfDaysInMonth(year, indexOfMonth));
			objResultTable1.setEGridPerDay(new BigDecimal(eGridPerDay).setScale(2,RoundingMode.HALF_UP));
			/* END OF calculating E_ Grid (MWh) */
			/* Caculating Produced Useful Energy, Collection Loss and System Loss */
			Double producedUsefulEnergy = eGridPerDay;
			objResultTable1.setProducedUsefulEnergy(new BigDecimal(producedUsefulEnergy).setScale(2,RoundingMode.HALF_UP));
			Double collectionLoss = arrNomEnrgy_kWh_kWp_perDay - energyAtMPPTMWhPerDay;
			objResultTable1.setCollectionLoss(new BigDecimal(collectionLoss).setScale(2,RoundingMode.HALF_UP));
			Double systemLoss = availableEnergyAtInverterOutputPerDay - eGridPerDay;
			objResultTable1.setSystemLoss(new BigDecimal(systemLoss).setScale(2,RoundingMode.HALF_UP));
			/* END OF Caculating Produced Useful Energy, Collection Loss and System Loss */
			/* Calculating Performance Ratio */
			Double globInc = irrDtos.get(i).getGlob_inc();
			double performanceRatio = (eGridMWh*1000)/(globInc*pvmodule.getModulearea()*pvmodule.getModule_efficiency_at_stc());
			System.out.println("val1 = "+eGridMWh*1000);
			System.out.println("val2 = "+globInc);
			System.out.println("val3 = "+pvmodule.getModulearea());
			System.out.println("val4 = "+pvmodule.getModule_efficiency_at_stc());
			System.out.println((eGridMWh*1000)/(globInc*pvmodule.getModulearea()*pvmodule.getModule_efficiency_at_stc()));
			double pr= performanceRatio*100;
			objResultTable1.setPerformanceRatio(new BigDecimal(pr).setScale(2,RoundingMode.HALF_UP));
			/* END OF calculating Performance Ratio*/
			this.resultTable1Repo.save(objResultTable1);
			eff.add(objResultTable1);
		}
		List<ResultTableDto> list = eff.stream().map(item -> this.modelMapper.map(item, ResultTableDto.class))
				.collect(Collectors.toList());
		return list;
	}
	
}
