package com.hospital.pharmacy.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class MedicationBatchDTO {
	@NotBlank(message = "Batch number is required.")
	private String batchNumber;
	@PositiveOrZero(message = "Stock quantity cannot be negative.")
	private int stockQuantity;
	@NotNull(message = "Must specify batch expiry date.")
	@Future(message = "Expiry date must be in the future.")
	private LocalDate expiryDate;
	@NotNull(message = "Must specify medication ID.")
	private Long medicationId;
	
	public MedicationBatchDTO() {}
	
	public MedicationBatchDTO(String batchNumber, int stockQuantity, LocalDate expiryDate, Long medicationId) {
		this.batchNumber = batchNumber;
		this.stockQuantity = stockQuantity;
		this.expiryDate = expiryDate;
		this.medicationId = medicationId;
	}

	public String getBatchNumber() {
		return batchNumber;
	}

	public void setBatchNumber(String batchNumber) {
		this.batchNumber = batchNumber;
	}

	public int getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Long getMedicationId() {
	    return medicationId;
	}

	public void setMedicationId(Long medicationId) {
	    this.medicationId = medicationId;
	}
}
