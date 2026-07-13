package com.aladdinworks.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.aladdinworks.dao.GenericDAO;
import com.aladdinworks.service.GenericService;
import com.aladdinworks.service.impl.GenericServiceImpl;
import com.aladdinworks.dao.DataCenterDAO;
import com.aladdinworks.domain.DataCenter;
import com.aladdinworks.dto.DataCenterDTO;
import com.aladdinworks.dto.DataCenterSearchDTO;
import com.aladdinworks.dto.DataCenterPageDTO;
import com.aladdinworks.dto.DataCenterConvertCriteriaDTO;
import com.aladdinworks.dto.common.RequestDTO;
import com.aladdinworks.dto.common.ResultDTO;
import com.aladdinworks.service.DataCenterService;
import com.aladdinworks.util.ControllerUtils;


@Service
public class DataCenterServiceImpl extends GenericServiceImpl<DataCenter, Integer> implements DataCenterService {

    private final static Logger logger = LoggerFactory.getLogger(DataCenterServiceImpl.class);

	@Autowired
	DataCenterDAO dataCenterDao;

	

	@Override
	public GenericDAO<DataCenter, Integer> getDAO() {
		return (GenericDAO<DataCenter, Integer>) dataCenterDao;
	}
	
	public List<DataCenter> findAll () {
		List<DataCenter> dataCenters = dataCenterDao.findAll();
		
		return dataCenters;	
		
	}

	public ResultDTO addDataCenter(DataCenterDTO dataCenterDTO, RequestDTO requestDTO) {

		DataCenter dataCenter = new DataCenter();

		dataCenter.setDataCenterId(dataCenterDTO.getDataCenterId());

		dataCenter.setName(dataCenterDTO.getName());

		dataCenter.setFacilityCode(dataCenterDTO.getFacilityCode());

		dataCenter.setGeographicCoordinates(dataCenterDTO.getGeographicCoordinates());

		dataCenter.setLocalTimeZone(dataCenterDTO.getLocalTimeZone());

		dataCenter.setOperationalStatus(dataCenterDTO.getOperationalStatus());

		dataCenter.setFacilityTier(dataCenterDTO.getFacilityTier());

		dataCenter.setCapacity(dataCenterDTO.getCapacity());

		dataCenter.setCurrentUtilization(dataCenterDTO.getCurrentUtilization());

		dataCenter.setRackCount(dataCenterDTO.getRackCount());

		dataCenter.setServerCount(dataCenterDTO.getServerCount());

		dataCenter.setNetworkDeviceCount(dataCenterDTO.getNetworkDeviceCount());

		dataCenter.setStorageDeviceCount(dataCenterDTO.getStorageDeviceCount());

		dataCenter.setPowerUsage(dataCenterDTO.getPowerUsage());

		dataCenter.setPue(dataCenterDTO.getPue());

		dataCenter.setCurrentTemperature(dataCenterDTO.getCurrentTemperature());

		dataCenter.setCurrentHumidity(dataCenterDTO.getCurrentHumidity());

		dataCenter.setCoolingLoad(dataCenterDTO.getCoolingLoad());

		dataCenter.setNetworkThroughput(dataCenterDTO.getNetworkThroughput());

		dataCenter.setActiveAlertCount(dataCenterDTO.getActiveAlertCount());

		dataCenter.setUptimePercentage(dataCenterDTO.getUptimePercentage());

		dataCenter.setFacilityManager(dataCenterDTO.getFacilityManager());

		dataCenter.setLastInspectionDate(dataCenterDTO.getLastInspectionDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		dataCenter = dataCenterDao.save(dataCenter);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<DataCenter> getAllDataCenters(Pageable pageable) {
		return dataCenterDao.findAll(pageable);
	}

	public Page<DataCenter> getAllDataCenters(Specification<DataCenter> spec, Pageable pageable) {
		return dataCenterDao.findAll(spec, pageable);
	}

	public ResponseEntity<DataCenterPageDTO> getDataCenters(DataCenterSearchDTO dataCenterSearchDTO) {
	
			Integer dataCenterId = dataCenterSearchDTO.getDataCenterId(); 
 			String name = dataCenterSearchDTO.getName(); 
 			String facilityCode = dataCenterSearchDTO.getFacilityCode(); 
 			String geographicCoordinates = dataCenterSearchDTO.getGeographicCoordinates(); 
 			String localTimeZone = dataCenterSearchDTO.getLocalTimeZone(); 
 			String operationalStatus = dataCenterSearchDTO.getOperationalStatus(); 
 			String facilityTier = dataCenterSearchDTO.getFacilityTier(); 
               			String facilityManager = dataCenterSearchDTO.getFacilityManager(); 
 			Date lastInspectionDate = dataCenterSearchDTO.getLastInspectionDate();
 			String sortBy = dataCenterSearchDTO.getSortBy();
			String sortOrder = dataCenterSearchDTO.getSortOrder();
			String searchQuery = dataCenterSearchDTO.getSearchQuery();
			Integer page = dataCenterSearchDTO.getPage();
			Integer size = dataCenterSearchDTO.getSize();

	        Specification<DataCenter> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, dataCenterId, "dataCenterId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, facilityCode, "facilityCode"); 
			
			spec = ControllerUtils.andIfNecessary(spec, geographicCoordinates, "geographicCoordinates"); 
			
			spec = ControllerUtils.andIfNecessary(spec, localTimeZone, "localTimeZone"); 
			
			spec = ControllerUtils.andIfNecessary(spec, operationalStatus, "operationalStatus"); 
			
			spec = ControllerUtils.andIfNecessary(spec, facilityTier, "facilityTier"); 
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			spec = ControllerUtils.andIfNecessary(spec, facilityManager, "facilityManager"); 
			
			spec = ControllerUtils.andIfNecessary(spec, lastInspectionDate, "lastInspectionDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("facilityCode")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("geographicCoordinates")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("localTimeZone")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("operationalStatus")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("facilityTier")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("facilityManager")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<DataCenter> dataCenters = this.getAllDataCenters(spec, pageable);
		
		//System.out.println(String.valueOf(dataCenters.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(dataCenters.getTotalPages()));
		
		List<DataCenter> dataCentersList = dataCenters.getContent();
		
		DataCenterConvertCriteriaDTO convertCriteria = new DataCenterConvertCriteriaDTO();
		List<DataCenterDTO> dataCenterDTOs = this.convertDataCentersToDataCenterDTOs(dataCentersList,convertCriteria);
		
		DataCenterPageDTO dataCenterPageDTO = new DataCenterPageDTO();
		dataCenterPageDTO.setDataCenters(dataCenterDTOs);
		dataCenterPageDTO.setTotalElements(dataCenters.getTotalElements());
		return ResponseEntity.ok(dataCenterPageDTO);
	}

	public List<DataCenterDTO> convertDataCentersToDataCenterDTOs(List<DataCenter> dataCenters, DataCenterConvertCriteriaDTO convertCriteria) {
		
		List<DataCenterDTO> dataCenterDTOs = new ArrayList<DataCenterDTO>();
		
		for (DataCenter dataCenter : dataCenters) {
			dataCenterDTOs.add(convertDataCenterToDataCenterDTO(dataCenter,convertCriteria));
		}
		
		return dataCenterDTOs;

	}
	
	public DataCenterDTO convertDataCenterToDataCenterDTO(DataCenter dataCenter, DataCenterConvertCriteriaDTO convertCriteria) {
		
		DataCenterDTO dataCenterDTO = new DataCenterDTO();

		dataCenterDTO.setDataCenterId(dataCenter.getDataCenterId());

		dataCenterDTO.setName(dataCenter.getName());

		dataCenterDTO.setFacilityCode(dataCenter.getFacilityCode());

		dataCenterDTO.setGeographicCoordinates(dataCenter.getGeographicCoordinates());

		dataCenterDTO.setLocalTimeZone(dataCenter.getLocalTimeZone());

		dataCenterDTO.setOperationalStatus(dataCenter.getOperationalStatus());

		dataCenterDTO.setFacilityTier(dataCenter.getFacilityTier());

		dataCenterDTO.setCapacity(dataCenter.getCapacity());

		dataCenterDTO.setCurrentUtilization(dataCenter.getCurrentUtilization());

		dataCenterDTO.setRackCount(dataCenter.getRackCount());

		dataCenterDTO.setServerCount(dataCenter.getServerCount());

		dataCenterDTO.setNetworkDeviceCount(dataCenter.getNetworkDeviceCount());

		dataCenterDTO.setStorageDeviceCount(dataCenter.getStorageDeviceCount());

		dataCenterDTO.setPowerUsage(dataCenter.getPowerUsage());

		dataCenterDTO.setPue(dataCenter.getPue());

		dataCenterDTO.setCurrentTemperature(dataCenter.getCurrentTemperature());

		dataCenterDTO.setCurrentHumidity(dataCenter.getCurrentHumidity());

		dataCenterDTO.setCoolingLoad(dataCenter.getCoolingLoad());

		dataCenterDTO.setNetworkThroughput(dataCenter.getNetworkThroughput());

		dataCenterDTO.setActiveAlertCount(dataCenter.getActiveAlertCount());

		dataCenterDTO.setUptimePercentage(dataCenter.getUptimePercentage());

		dataCenterDTO.setFacilityManager(dataCenter.getFacilityManager());

		dataCenterDTO.setLastInspectionDate(dataCenter.getLastInspectionDate());
		
		return dataCenterDTO;
	}

	public ResultDTO updateDataCenter(DataCenterDTO dataCenterDTO, RequestDTO requestDTO) {
		
		DataCenter dataCenter = dataCenterDao.getById(dataCenterDTO.getDataCenterId());
		
		dataCenter.setDataCenterId(ControllerUtils.setValue(dataCenter.getDataCenterId(), dataCenterDTO.getDataCenterId()));
		
		dataCenter.setName(ControllerUtils.setValue(dataCenter.getName(), dataCenterDTO.getName()));
		
		dataCenter.setFacilityCode(ControllerUtils.setValue(dataCenter.getFacilityCode(), dataCenterDTO.getFacilityCode()));
		
		dataCenter.setGeographicCoordinates(ControllerUtils.setValue(dataCenter.getGeographicCoordinates(), dataCenterDTO.getGeographicCoordinates()));
		
		dataCenter.setLocalTimeZone(ControllerUtils.setValue(dataCenter.getLocalTimeZone(), dataCenterDTO.getLocalTimeZone()));
		
		dataCenter.setOperationalStatus(ControllerUtils.setValue(dataCenter.getOperationalStatus(), dataCenterDTO.getOperationalStatus()));
		
		dataCenter.setFacilityTier(ControllerUtils.setValue(dataCenter.getFacilityTier(), dataCenterDTO.getFacilityTier()));
		
		dataCenter.setCapacity(ControllerUtils.setValue(dataCenter.getCapacity(), dataCenterDTO.getCapacity()));
		
		dataCenter.setCurrentUtilization(ControllerUtils.setValue(dataCenter.getCurrentUtilization(), dataCenterDTO.getCurrentUtilization()));
		
		dataCenter.setRackCount(ControllerUtils.setValue(dataCenter.getRackCount(), dataCenterDTO.getRackCount()));
		
		dataCenter.setServerCount(ControllerUtils.setValue(dataCenter.getServerCount(), dataCenterDTO.getServerCount()));
		
		dataCenter.setNetworkDeviceCount(ControllerUtils.setValue(dataCenter.getNetworkDeviceCount(), dataCenterDTO.getNetworkDeviceCount()));
		
		dataCenter.setStorageDeviceCount(ControllerUtils.setValue(dataCenter.getStorageDeviceCount(), dataCenterDTO.getStorageDeviceCount()));
		
		dataCenter.setPowerUsage(ControllerUtils.setValue(dataCenter.getPowerUsage(), dataCenterDTO.getPowerUsage()));
		
		dataCenter.setPue(ControllerUtils.setValue(dataCenter.getPue(), dataCenterDTO.getPue()));
		
		dataCenter.setCurrentTemperature(ControllerUtils.setValue(dataCenter.getCurrentTemperature(), dataCenterDTO.getCurrentTemperature()));
		
		dataCenter.setCurrentHumidity(ControllerUtils.setValue(dataCenter.getCurrentHumidity(), dataCenterDTO.getCurrentHumidity()));
		
		dataCenter.setCoolingLoad(ControllerUtils.setValue(dataCenter.getCoolingLoad(), dataCenterDTO.getCoolingLoad()));
		
		dataCenter.setNetworkThroughput(ControllerUtils.setValue(dataCenter.getNetworkThroughput(), dataCenterDTO.getNetworkThroughput()));
		
		dataCenter.setActiveAlertCount(ControllerUtils.setValue(dataCenter.getActiveAlertCount(), dataCenterDTO.getActiveAlertCount()));
		
		dataCenter.setUptimePercentage(ControllerUtils.setValue(dataCenter.getUptimePercentage(), dataCenterDTO.getUptimePercentage()));
		
		dataCenter.setFacilityManager(ControllerUtils.setValue(dataCenter.getFacilityManager(), dataCenterDTO.getFacilityManager()));
		
		dataCenter.setLastInspectionDate(ControllerUtils.setValue(dataCenter.getLastInspectionDate(), dataCenterDTO.getLastInspectionDate()));

        dataCenter = dataCenterDao.save(dataCenter);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public DataCenterDTO getDataCenterDTOById(Integer dataCenterId) {
	
		DataCenter dataCenter = dataCenterDao.getById(dataCenterId);
		
		DataCenterConvertCriteriaDTO convertCriteria = new DataCenterConvertCriteriaDTO();
		return(this.convertDataCenterToDataCenterDTO(dataCenter,convertCriteria));
	}

}
