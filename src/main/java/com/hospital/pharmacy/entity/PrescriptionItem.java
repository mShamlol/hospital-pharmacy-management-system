package com.hospital.pharmacy.entity;

import java.time.LocalDateTime;

import com.hospital.pharmacy.DTO.PrescriptionItemDTO;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "prescription_items")
public class PrescriptionItem {
	 @EmbeddedId
	    private PrescriptionItemId id;
	 
	 @MapsId("prescriptionId")
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumn(name = "prescription_id")
	 private Prescription prescription;
	 
	 @MapsId("medicationId")
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumn(name = "medication_id")
	 private Medication medication;
	 
	 @Column(name = "quantity", nullable = false)
	 private int quantity;
	 
	 @Column(name = "dosage_instructions", nullable = false, length = 255)
	 private String dosageInstructions;
	 
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumn(name = "dispensed_by_pharmacist_id")
	 private Staff pharmacist;
	 
	 @Column(name = "dispensed_at")
	 private LocalDateTime dispensedAt;
	 
	 @ManyToOne(fetch = FetchType.LAZY)
	 @JoinColumn(name = "batch_id", nullable = true)
	 private MedicationBatch batch;
	 
	 public PrescriptionItem(PrescriptionItemDTO data) {
		 quantity = data.getQuantity();
		 dosageInstructions = data.getDosageInstructions();
	    }

	    public PrescriptionItem() {}

		public Prescription getPrescription() {
			return prescription;
		}

		public void setPrescription(Prescription prescription) {
			this.prescription = prescription;
		}

		public Medication getMedication() {
			return medication;
		}

		public void setMedication(Medication medication) {
			this.medication = medication;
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

		public Staff getPharmacist() {
			return pharmacist;
		}

		public void setPharmacist(Staff pharmacist) {
			this.pharmacist = pharmacist;
		}

		public LocalDateTime getDispensedAt() {
			return dispensedAt;
		}

		public void setDispensedAt(LocalDateTime dispensedAt) {
			this.dispensedAt = dispensedAt;
		}

		public PrescriptionItemId getId() {
			return id;
		}

		public MedicationBatch getBatch() {
			return batch;
		}
		public void setBatch(MedicationBatch batch) {
		    this.batch = batch;
		}
}
