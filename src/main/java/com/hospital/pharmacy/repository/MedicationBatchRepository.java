package com.hospital.pharmacy.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.pharmacy.entity.MedicationBatch;

public interface MedicationBatchRepository extends JpaRepository<MedicationBatch, Long>{
	List<MedicationBatch> findByMedicationId(Long medicationId);
	boolean existsByMedicationIdAndBatchNumber(Long medicationId, String batchNumber);
	List<MedicationBatch> findByMedicationIdAndStockQuantityGreaterThanEqualAndExpiryDateGreaterThan(Long medicationId, int quantity, LocalDate today);
}
