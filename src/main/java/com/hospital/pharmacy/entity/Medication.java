package com.hospital.pharmacy.entity;

import com.hospital.pharmacy.DTO.MedicationDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "medications")

public class Medication {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "name", nullable = false, length = 120)
	private String name;
	
	@Column(name = "dosage_form", nullable = false, length = 50)
	private String dosageForm;
	
	@Column(name = "concentration", nullable = false, length = 50)
	private String concentration;
	
	public Medication(MedicationDTO data) {
		name = data.getName();
		dosageForm = data.getDosageForm();
		concentration = data.getConcentration();
	}
	
	public Medication() {}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDosageForm() {
		return dosageForm;
	}

	public void setDosageForm(String dosageForm) {
		this.dosageForm = dosageForm;
	}

	public String getConcentration() {
		return concentration;
	}

	public void setConcentration(String concentration) {
		this.concentration = concentration;
	}
}
