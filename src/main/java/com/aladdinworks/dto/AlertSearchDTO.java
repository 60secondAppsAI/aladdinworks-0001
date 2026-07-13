package com.aladdinworks.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AlertSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer alertId;
	
	private String severity;
	
	private String state;
	
	private Integer facilityId;
	
	private String category;
	
	private String description;
	
	private Date timestamp;
	
	private boolean acknowledged;
	
	private String assignedOperator;
	
	private Integer relatedEquipmentId;
	
}
