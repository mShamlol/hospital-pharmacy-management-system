package com.hospital.pharmacy.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PrescriptionItemDTO {
	@Positive(message = "Quantity must be greater than zero.")
	private int quantity;
	@NotBlank(message = "Must specify instructions.")
	private String dosageInstructions;
	@NotNull(message = "Must specify a prescription")
	private Long prescriptionId;
	@NotNull(message = "Must specify a medication")
	private Long medicationId;
	 
	 public PrescriptionItemDTO() {}
	 
	 public PrescriptionItemDTO(int quantity, String dosageInstructions, Long prescriptionId, Long medicationId) {
		 this.quantity = quantity;
		 this.dosageInstructions = dosageInstructions;
		 this.prescriptionId = prescriptionId;
		 this.medicationId = medicationId;
	 }

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getDosageInstructions() {
		return dosageInstructions;
	}

	public void setDosageInstructions(String dosageInstructions) {
		this.dosageInstructions = dosageInstructions;
	}

	public Long getPrescriptionId() {
		return prescriptionId;
	}

	public void setPrescriptionId(Long prescriptionId) {
		this.prescriptionId = prescriptionId;
	}

	public Long getMedicationId() {
		return medicationId;
	}

	public void setMedicationId(Long medicationId) {
		this.medicationId = medicationId;
	}
}
