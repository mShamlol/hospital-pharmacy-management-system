package com.hospital.pharmacy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.pharmacy.entity.Medication;

public interface MedicationRepository extends JpaRepository<Medication, Long>{
	boolean existsByNameAndConcentrationAndDosageForm(String name, String concentration, String dosageForm);
}
