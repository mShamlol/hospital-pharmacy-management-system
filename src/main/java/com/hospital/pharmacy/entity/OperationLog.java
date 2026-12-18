package com.hospital.pharmacy.entity;

import java.time.LocalDateTime;

import com.hospital.pharmacy.DTO.OperationLogDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "operation_logs")
public class OperationLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private Staff user;
	
	@Column(name = "action_type", nullable = false, length = 50)
	private String actionType;
	
	@Column(name = "quantity_change", nullable = true)
	private Integer quantityChange;
	
	@Column(name = "details", nullable = false, length = 1000)
	private String details;
	
	@Column(name = "created_at", nullable = false)
	 private LocalDateTime createdAt;
	
	public OperationLog(OperationLogDTO data) {
		user = data.getUser();
		actionType = data.getActionType();
		quantityChange = data.getQuantityChange();
		details = data.getDetails();
		createdAt = data.getCreatedAt();
	}
	
	public OperationLog() {}

	public Staff getUser() {
		return user;
	}

	public void setUser(Staff user) {
		this.user = user;
	}

	public String getActionType() {
		return actionType;
	}

	public void setActionType(String actionType) {
		this.actionType = actionType;
	}

	public Integer getQuantityChange() {
		return quantityChange;
	}

	public void setQuantityChange(Integer quantityChange) {
		this.quantityChange = quantityChange;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}
}
