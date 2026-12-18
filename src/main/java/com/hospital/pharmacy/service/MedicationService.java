package com.hospital.pharmacy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.pharmacy.entity.Medication;
import com.hospital.pharmacy.repository.MedicationRepository;

@Service
public class MedicationService {
	private final MedicationRepository medicationRepository;
	
	public MedicationService(MedicationRepository medicationRepository) {
		this.medicationRepository = medicationRepository;
	}
	
	public Medication addMedication(Medication medication) {
		if(medication == null){
			throw new IllegalArgumentException("Medication can't be null.");
		}
		if(medication.getName() == null || medication.getName().isBlank()) {
			throw new IllegalArgumentException("Medication name can't be blank.");
		}
		medication.setName(medication.getName().trim().toLowerCase());
		if(medication.getConcentration() == null || medication.getConcentration().isBlank()) {
			throw new IllegalArgumentException("Medication concentration can't be empty.");
		}
		medication.setConcentration(medication.getConcentration().trim().toLowerCase());
		if(medication.getDosageForm() == null || medication.getDosageForm().isBlank()) {
			throw new IllegalArgumentException("Medication dosage form can't be empty.");
		}
		medication.setDosageForm(medication.getDosageForm().trim().toLowerCase());
		if(medicationRepository.existsByNameAndConcentrationAndDosageForm(medication.getName(),medication.getConcentration(),medication.getDosageForm())){
			throw new IllegalArgumentException("Medication already exists.");
		}
		return medicationRepository.save(medication);
	}
	
	public List<Medication> getAllMedications() {
	    return medicationRepository.findAll();
	}
}
