package com.hospital.pharmacy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.pharmacy.entity.PrescriptionItem;
import com.hospital.pharmacy.entity.PrescriptionItemId;

public interface PrescriptionItemRepository extends JpaRepository<PrescriptionItem, PrescriptionItemId>{
	List<PrescriptionItem> findByPrescriptionId(Long prescriptionId);
	List<PrescriptionItem> findByPrescriptionIdAndDispensedAtIsNull(Long prescriptionId);
	List<PrescriptionItem> findByDispensedAtIsNull();
}
