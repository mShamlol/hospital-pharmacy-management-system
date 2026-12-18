package com.hospital.pharmacy.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class PrescriptionItemId {

    @Column(name = "prescription_id")
    private Long prescriptionId;

    @Column(name = "medication_id")
    private Long medicationId;

    public PrescriptionItemId() {
    }
    
    public PrescriptionItemId(Long prescriptionId, Long medicationId) {
		this.prescriptionId = prescriptionId;
		this.medicationId = medicationId;
	}

	@Override
    public boolean equals(Object o) {

        if (this == o)
            return true;

        if (!(o instanceof PrescriptionItemId))
            return false;

        PrescriptionItemId other = (PrescriptionItemId) o;

        return Objects.equals(prescriptionId, other.prescriptionId) && Objects.equals(medicationId, other.medicationId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(prescriptionId, medicationId);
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