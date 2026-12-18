package com.hospital.pharmacy.DTO;

import jakarta.validation.constraints.NotNull;

public class DispenseDTO {
	@NotNull
    private Long prescriptionId;
    @NotNull
    private Long medicationId;
    @NotNull
    private Long batchId;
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
	public Long getBatchId() {
		return batchId;
	}
	public void setBatchId(Long batchId) {
		this.batchId = batchId;
	}
}
