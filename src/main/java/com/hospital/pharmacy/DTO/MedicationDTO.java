package com.hospital.pharmacy.DTO;

import jakarta.validation.constraints.NotBlank;

public class MedicationDTO {
	@NotBlank(message = "Name is required.")
	private String name;
	@NotBlank(message = "Dosage form is required.")
	private String dosageForm;
	@NotBlank(message = "Concentration is required.")
	private String concentration;
	
	public MedicationDTO() {}
	
	public MedicationDTO(String name, String dosageForm, String concentration){
		this.name = name;
		this.dosageForm = dosageForm;
		this.concentration = concentration;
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
