package com.aladdinworks.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class DataCenterDTO {

	private Integer dataCenterId;

	private String name;

	private String facilityCode;

	private String geographicCoordinates;

	private String localTimeZone;

	private String operationalStatus;

	private String facilityTier;

	private double capacity;

	private double currentUtilization;

	private int rackCount;

	private int serverCount;

	private int networkDeviceCount;

	private int storageDeviceCount;

	private double powerUsage;

	private double pue;

	private double currentTemperature;

	private double currentHumidity;

	private double coolingLoad;

	private double networkThroughput;

	private int activeAlertCount;

	private double uptimePercentage;

	private String facilityManager;

	private Date lastInspectionDate;






}
