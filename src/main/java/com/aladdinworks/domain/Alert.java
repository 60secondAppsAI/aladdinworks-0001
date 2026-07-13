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
@Table(name="alerts")
@Getter @Setter @NoArgsConstructor
public class Alert {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="alert_id")
	private Integer alertId;
    
  	@Column(name="severity")
	private String severity;
    
  	@Column(name="state")
	private String state;
    
  	@Column(name="facility_id")
	private Integer facilityId;
    
  	@Column(name="category")
	private String category;
    
  	@Column(name="description")
	private String description;
    
  	@Column(name="timestamp")
	private Date timestamp;
    
  	@Column(name="acknowledged")
	private boolean acknowledged;
    
  	@Column(name="assigned_operator")
	private String assignedOperator;
    
  	@Column(name="related_equipment_id")
	private Integer relatedEquipmentId;
    

}
