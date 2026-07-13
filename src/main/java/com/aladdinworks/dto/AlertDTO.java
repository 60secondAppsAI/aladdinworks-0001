package com.aladdinworks.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class AlertDTO {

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
