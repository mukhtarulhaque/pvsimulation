package com.codehues.pvsolution.services.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codehues.pvsolution.entities.ResultTable2;
import com.codehues.pvsolution.entities.InverterModule;
import com.codehues.pvsolution.entities.OWIrradiance;
import com.codehues.pvsolution.entities.PVModule;
import com.codehues.pvsolution.entities.Project;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.GtiDto;
import com.codehues.pvsolution.payloads.OWIrradianceDto;
import com.codehues.pvsolution.payloads.ProjectDto;
import com.codehues.pvsolution.payloads.ResultResponse2;
import com.codehues.pvsolution.payloads.ResultTable2Dto;
import com.codehues.pvsolution.repositories.ResultTable2Repo;
import com.codehues.pvsolution.repositories.ProjectRepo;
import com.codehues.pvsolution.services.GtiService;
import com.codehues.pvsolution.services.OWIrradianceService;
import com.codehues.pvsolution.services.ResultTable2Service;
import com.codehues.pvsolution.utils.DaysInMonthCalculator;
import com.codehues.pvsolution.utils.YearAndMonth;

@Service
public class ResultTable2ServiceImpl implements ResultTable2Service {

	@Autowired
	private ProjectRepo projectRepo;

	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private OWIrradianceService owIrradianceService;

	@Autowired
	private GtiService gtiService;

	@Autowired
	private YearAndMonth yearAndMonth;

	@Autowired
	private ResultTable2Repo resultTable2Repo;

	private List<ResultTable2> eff;

	//private Integer yearOfProject;
	
	@Override
	public List<ResultTable2Dto> findByProjectId(Integer projectId) {
		// TODO Auto-generated method stub
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found", ":ID ", projectId));
		List<ResultTable2> eff = this.resultTable2Repo.findByProject(project);
		List<ResultTable2Dto> dto = eff.stream()
				.map(item -> this.modelMapper.map(item, ResultTable2Dto.class)).collect(Collectors.toList());
		return dto;
	}
	
	@Override
	public ResultResponse2 createResultTable2(Integer projectId) {
		// TODO Auto-generated method stub
		eff = new ArrayList<ResultTable2>();
		Project project = this.projectRepo.findById(projectId)
				.orElseThrow(() -> new ResourceNotFoundException("Project not found", ":ID:", projectId));
		//ProjectDto projectDto = this.modelMapper.map(project, ProjectDto.class);
		//List<IrradiationDto> irrDtos = this.irradiationService.getDataByProject(projectId);
		List<GtiDto> gtiDto = this.gtiService.findByProject(projectId);
		//List<OWIrradianceDto> owIrradiance = this.owIrradianceService.findByProject(projectId);
		//year = irrDtos.get(0).getYear();
		//yearOfProject = project.getYear();
		List<ResultTable2> data = this.resultTable2Repo.findByProject(project);
//		List<ResultTable1Dto> res = TestClass.findResultByProject(projectRepo, modelMapper, effectiveIrradiationRepo, projectId);
		System.out.println("dto size = = " + data.size());
		if (data.size() == 0) {
			List<ResultTable2Dto> resultSet = createEntriesForResultTable2(project, gtiDto);
		}
		else {
			List<ResultTable2Dto> blank =  new ArrayList<ResultTable2Dto>();
			return new ResultResponse2(blank,"Result Table for Project ID: "+projectId+" is already exists!");
		}
		List<ResultTable2Dto> results = eff.stream().map(item->this.modelMapper.map(item, ResultTable2Dto.class)).collect(Collectors.toList());
		
		return new ResultResponse2(results,"Result Table in the Database Has been created successfully");
	}
	private List<ResultTable2Dto> createEntriesForResultTable2(Project project, List<GtiDto> gtiDto) {
		// TODO Auto-generated method stub
		double soilingLoss = 0.03;
		double groundReflectionLossOnFrontSide=100;
		System.out.println("FROM createEntriesForResultTable1 METHOD!!!");
		//GlobalIrradiationDto globIrrDto = this.globalIrradiationService.getGlobalIrradiationByProjectAndYear(project.getProjectId(), year);
		Double globalIncidentInCollPlane=0.0;
		Double sumGhi=0.0;
		Double sumGti=0.0;
		for (int j = 0; j < gtiDto.size(); j++) {
			sumGhi = sumGhi+gtiDto.get(j).getGhi();
			sumGti = sumGti+gtiDto.get(j).getGti();
		}
		globalIncidentInCollPlane = (sumGhi-sumGti)/sumGti+100;
		System.out.println("globalIncidentInCollPlane = "+globalIncidentInCollPlane);
		for (int i = 0; i < gtiDto.size(); i++) {
			ResultTable2 objResultTable1 = new ResultTable2();
			Double glob_hor = gtiDto.get(i).getGhi();
			String month = gtiDto.get(i).getMonth();
			int year = project.getYear();
			//double globEffIrr = gtiDto.get(i).getEffectiveIrradiance();
			double globEffIrr = glob_hor * (globalIncidentInCollPlane/100)
					* 0.9839 * gtiDto.get(i).getIAMFactor()
					* ((100-soilingLoss)/100) * (groundReflectionLossOnFrontSide/100);
			
			objResultTable1.setGlobalEffIrradiance(new BigDecimal(globEffIrr).setScale(2,RoundingMode.HALF_UP));
			objResultTable1.setMonth(month);
			objResultTable1.setYear(year);
			objResultTable1.setProject(project);
			System.out.println(project.getDesignConfig().getDesignId());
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
			System.out.println("E-Grid (MWh) = "+eGridMWh);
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
			Double globInc = gtiDto.get(i).getGti();
			double performanceRatio = (eGridMWh*1000)/(globInc*pvmodule.getModulearea()*pvmodule.getModule_efficiency_at_stc());
			System.out.println("val1 = "+eGridMWh);
			System.out.println("val2 = "+globInc);
			System.out.println("val3 = "+pvmodule.getModulearea());
			System.out.println("val4 = "+pvmodule.getModule_efficiency_at_stc());
			System.out.println((eGridMWh*1000)/(globInc*pvmodule.getModulearea()*pvmodule.getModule_efficiency_at_stc()));
			double pr= performanceRatio*100;
			objResultTable1.setPerformanceRatio(new BigDecimal(pr).setScale(2,RoundingMode.HALF_UP));
			/* END OF calculating Performance Ratio*/
			this.resultTable2Repo.save(objResultTable1);
			eff.add(objResultTable1);
		}
		List<ResultTable2Dto> list = eff.stream().map(item -> this.modelMapper.map(item, ResultTable2Dto.class))
				.collect(Collectors.toList());
		return list;
	}
	
}
