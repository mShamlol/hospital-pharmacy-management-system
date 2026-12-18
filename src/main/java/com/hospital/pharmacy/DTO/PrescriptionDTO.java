package com.hospital.pharmacy.DTO;

import jakarta.validation.constraints.NotNull;

public class PrescriptionDTO {
	@NotNull(message = "Must specify a patient.")
	private Long patientId;
	
	public PrescriptionDTO() {}
	
	public PrescriptionDTO(Long doctorId, Long patientId) {
		this.patientId = patientId;
	}

	public Long getPatientId() {
		return patientId;
	}

	public void setPatientId(Long patientId) {
		this.patientId = patientId;
	}
}
