package com.hospital.pharmacy.DTO;

import java.time.LocalDateTime;

import com.hospital.pharmacy.entity.Staff;

import jakarta.validation.constraints.NotBlank;

public class OperationLogDTO {
	@NotBlank
	private Staff user;
	@NotBlank
	private String actionType;
	@NotBlank
	private Integer quantityChange;
	@NotBlank
	private String details;
	@NotBlank
	private LocalDateTime createdAt;
	
	public OperationLogDTO() {}
	
	public OperationLogDTO(Staff user, String actionType, Integer quantityChange, String details, LocalDateTime createdAt) {
		this.user = user;
		this.actionType = actionType;
		this.quantityChange = quantityChange;
		this.details = details;
		this.createdAt = createdAt;
	}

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
}
