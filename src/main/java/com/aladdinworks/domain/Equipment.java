package com.aladdinworks.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="equipments")
@Getter @Setter @NoArgsConstructor
public class Equipment {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="equipment_id")
	private Integer equipmentId;
    
  	@Column(name="asset_id")
	private String assetId;
    
  	@Column(name="equipment_name")
	private String equipmentName;
    
  	@Column(name="type")
	private String type;
    
  	@Column(name="manufacturer")
	private String manufacturer;
    
  	@Column(name="model")
	private String model;
    
  	@Column(name="serial_number")
	private String serialNumber;
    
  	@Column(name="data_center_id")
	private Integer dataCenterId;
    
  	@Column(name="room")
	private String room;
    
  	@Column(name="rack")
	private String rack;
    
  	@Column(name="rack_unit_position")
	private int rackUnitPosition;
    
  	@Column(name="ip_address")
	private String ipAddress;
    
  	@Column(name="operational_status")
	private String operationalStatus;
    
  	@Column(name="health_score")
	private double healthScore;
    
  	@Column(name="power_draw")
	private double powerDraw;
    
  	@Column(name="temperature")
	private double temperature;
    
  	@Column(name="cpu_utilization")
	private double cpuUtilization;
    
  	@Column(name="memory_utilization")
	private double memoryUtilization;
    
  	@Column(name="storage_utilization")
	private double storageUtilization;
    
  	@Column(name="network_utilization")
	private double networkUtilization;
    
  	@Column(name="firmware_version")
	private String firmwareVersion;
    
  	@Column(name="installed_date")
	private Date installedDate;
    
  	@Column(name="warranty_expiration")
	private Date warrantyExpiration;
    
  	@Column(name="last_maintenance_date")
	private Date lastMaintenanceDate;
    
  	@Column(name="next_maintenance_date")
	private Date nextMaintenanceDate;
    

}
