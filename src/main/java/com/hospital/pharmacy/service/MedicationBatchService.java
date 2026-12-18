package com.hospital.pharmacy.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.pharmacy.entity.Medication;
import com.hospital.pharmacy.entity.MedicationBatch;
import com.hospital.pharmacy.repository.MedicationBatchRepository;
import com.hospital.pharmacy.repository.MedicationRepository;

@Service
public class MedicationBatchService {
	private final MedicationBatchRepository medicationBatchRepository;
	private final MedicationRepository medicationRepository;
	
	public MedicationBatchService(MedicationBatchRepository medicationBatchRepository, MedicationRepository medicationRepository) {
		this.medicationBatchRepository = medicationBatchRepository;
		this.medicationRepository = medicationRepository;
	}
	
	public MedicationBatch addMedicationBatch(MedicationBatch medicationBatch, Long medicationId) {
		if(medicationBatch == null) {
			throw new IllegalArgumentException("Batch can't be null.");
		}
		if (medicationBatch.getStockQuantity() < 0) {
		    throw new IllegalArgumentException("Stock quantity cannot be negative.");
		}
		if (medicationBatch.getExpiryDate() == null || medicationBatch.getExpiryDate().isBefore(LocalDate.now())) {
		    throw new IllegalArgumentException("Invalid expiry date.");
		}
		if(medicationId == null){
			throw new IllegalArgumentException("Medication ID can't be null.");
		}
		if(medicationBatch.getBatchNumber() == null || medicationBatch.getBatchNumber().isBlank()){
			throw new IllegalArgumentException("Batch number can't be empty.");
		}
		medicationBatch.setBatchNumber(medicationBatch.getBatchNumber().trim().toUpperCase());
		if(medicationBatchRepository.existsByMedicationIdAndBatchNumber(medicationId, medicationBatch.getBatchNumber())){
			throw new IllegalArgumentException("Batch already exists.");
		}
		Medication medication = medicationRepository.findById(medicationId).orElseThrow(() -> new IllegalArgumentException("Medication ID not found."));
		medicationBatch.setMedication(medication);
		return medicationBatchRepository.save(medicationBatch);
	}
	
	public List<MedicationBatch> getAllMedicationBatches() {
	    return medicationBatchRepository.findAll();
	}
	
	public List<MedicationBatch> getAvailableBatches(Long medicationId) {
	    if (medicationId == null) {
	        throw new IllegalArgumentException("Medication ID cannot be null.");
	    }
	    return medicationBatchRepository.findByMedicationIdAndStockQuantityGreaterThanEqualAndExpiryDateGreaterThan(medicationId, 1, LocalDate.now());
	}
}
