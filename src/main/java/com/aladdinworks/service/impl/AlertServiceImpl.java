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
import com.aladdinworks.dao.AlertDAO;
import com.aladdinworks.domain.Alert;
import com.aladdinworks.dto.AlertDTO;
import com.aladdinworks.dto.AlertSearchDTO;
import com.aladdinworks.dto.AlertPageDTO;
import com.aladdinworks.dto.AlertConvertCriteriaDTO;
import com.aladdinworks.dto.common.RequestDTO;
import com.aladdinworks.dto.common.ResultDTO;
import com.aladdinworks.service.AlertService;
import com.aladdinworks.util.ControllerUtils;


@Service
public class AlertServiceImpl extends GenericServiceImpl<Alert, Integer> implements AlertService {

    private final static Logger logger = LoggerFactory.getLogger(AlertServiceImpl.class);

	@Autowired
	AlertDAO alertDao;

	

	@Override
	public GenericDAO<Alert, Integer> getDAO() {
		return (GenericDAO<Alert, Integer>) alertDao;
	}
	
	public List<Alert> findAll () {
		List<Alert> alerts = alertDao.findAll();
		
		return alerts;	
		
	}

	public ResultDTO addAlert(AlertDTO alertDTO, RequestDTO requestDTO) {

		Alert alert = new Alert();

		alert.setAlertId(alertDTO.getAlertId());

		alert.setSeverity(alertDTO.getSeverity());

		alert.setState(alertDTO.getState());

		alert.setFacilityId(alertDTO.getFacilityId());

		alert.setCategory(alertDTO.getCategory());

		alert.setDescription(alertDTO.getDescription());

		alert.setTimestamp(alertDTO.getTimestamp());

		alert.setAcknowledged(alertDTO.getAcknowledged());

		alert.setAssignedOperator(alertDTO.getAssignedOperator());

		alert.setRelatedEquipmentId(alertDTO.getRelatedEquipmentId());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		alert = alertDao.save(alert);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Alert> getAllAlerts(Pageable pageable) {
		return alertDao.findAll(pageable);
	}

	public Page<Alert> getAllAlerts(Specification<Alert> spec, Pageable pageable) {
		return alertDao.findAll(spec, pageable);
	}

	public ResponseEntity<AlertPageDTO> getAlerts(AlertSearchDTO alertSearchDTO) {
	
			Integer alertId = alertSearchDTO.getAlertId(); 
 			String severity = alertSearchDTO.getSeverity(); 
 			String state = alertSearchDTO.getState(); 
 			Integer facilityId = alertSearchDTO.getFacilityId(); 
 			String category = alertSearchDTO.getCategory(); 
 			String description = alertSearchDTO.getDescription(); 
 			Date timestamp = alertSearchDTO.getTimestamp();
  			String assignedOperator = alertSearchDTO.getAssignedOperator(); 
 			Integer relatedEquipmentId = alertSearchDTO.getRelatedEquipmentId(); 
 			String sortBy = alertSearchDTO.getSortBy();
			String sortOrder = alertSearchDTO.getSortOrder();
			String searchQuery = alertSearchDTO.getSearchQuery();
			Integer page = alertSearchDTO.getPage();
			Integer size = alertSearchDTO.getSize();

	        Specification<Alert> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, alertId, "alertId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, severity, "severity"); 
			
			spec = ControllerUtils.andIfNecessary(spec, state, "state"); 
			
			spec = ControllerUtils.andIfNecessary(spec, facilityId, "facilityId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, category, "category"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			spec = ControllerUtils.andIfNecessary(spec, timestamp, "timestamp");
			
			
			spec = ControllerUtils.andIfNecessary(spec, assignedOperator, "assignedOperator"); 
			
			spec = ControllerUtils.andIfNecessary(spec, relatedEquipmentId, "relatedEquipmentId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("severity")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("state")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("category")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("assignedOperator")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Alert> alerts = this.getAllAlerts(spec, pageable);
		
		//System.out.println(String.valueOf(alerts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(alerts.getTotalPages()));
		
		List<Alert> alertsList = alerts.getContent();
		
		AlertConvertCriteriaDTO convertCriteria = new AlertConvertCriteriaDTO();
		List<AlertDTO> alertDTOs = this.convertAlertsToAlertDTOs(alertsList,convertCriteria);
		
		AlertPageDTO alertPageDTO = new AlertPageDTO();
		alertPageDTO.setAlerts(alertDTOs);
		alertPageDTO.setTotalElements(alerts.getTotalElements());
		return ResponseEntity.ok(alertPageDTO);
	}

	public List<AlertDTO> convertAlertsToAlertDTOs(List<Alert> alerts, AlertConvertCriteriaDTO convertCriteria) {
		
		List<AlertDTO> alertDTOs = new ArrayList<AlertDTO>();
		
		for (Alert alert : alerts) {
			alertDTOs.add(convertAlertToAlertDTO(alert,convertCriteria));
		}
		
		return alertDTOs;

	}
	
	public AlertDTO convertAlertToAlertDTO(Alert alert, AlertConvertCriteriaDTO convertCriteria) {
		
		AlertDTO alertDTO = new AlertDTO();

		alertDTO.setAlertId(alert.getAlertId());

		alertDTO.setSeverity(alert.getSeverity());

		alertDTO.setState(alert.getState());

		alertDTO.setFacilityId(alert.getFacilityId());

		alertDTO.setCategory(alert.getCategory());

		alertDTO.setDescription(alert.getDescription());

		alertDTO.setTimestamp(alert.getTimestamp());

		alertDTO.setAcknowledged(alert.getAcknowledged());

		alertDTO.setAssignedOperator(alert.getAssignedOperator());

		alertDTO.setRelatedEquipmentId(alert.getRelatedEquipmentId());
		
		return alertDTO;
	}

	public ResultDTO updateAlert(AlertDTO alertDTO, RequestDTO requestDTO) {
		
		Alert alert = alertDao.getById(alertDTO.getAlertId());
		
		alert.setAlertId(ControllerUtils.setValue(alert.getAlertId(), alertDTO.getAlertId()));
		
		alert.setSeverity(ControllerUtils.setValue(alert.getSeverity(), alertDTO.getSeverity()));
		
		alert.setState(ControllerUtils.setValue(alert.getState(), alertDTO.getState()));
		
		alert.setFacilityId(ControllerUtils.setValue(alert.getFacilityId(), alertDTO.getFacilityId()));
		
		alert.setCategory(ControllerUtils.setValue(alert.getCategory(), alertDTO.getCategory()));
		
		alert.setDescription(ControllerUtils.setValue(alert.getDescription(), alertDTO.getDescription()));
		
		alert.setTimestamp(ControllerUtils.setValue(alert.getTimestamp(), alertDTO.getTimestamp()));
		
		alert.setAcknowledged(ControllerUtils.setValue(alert.getAcknowledged(), alertDTO.getAcknowledged()));
		
		alert.setAssignedOperator(ControllerUtils.setValue(alert.getAssignedOperator(), alertDTO.getAssignedOperator()));
		
		alert.setRelatedEquipmentId(ControllerUtils.setValue(alert.getRelatedEquipmentId(), alertDTO.getRelatedEquipmentId()));

        alert = alertDao.save(alert);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AlertDTO getAlertDTOById(Integer alertId) {
	
		Alert alert = alertDao.getById(alertId);
		
		AlertConvertCriteriaDTO convertCriteria = new AlertConvertCriteriaDTO();
		return(this.convertAlertToAlertDTO(alert,convertCriteria));
	}

}
