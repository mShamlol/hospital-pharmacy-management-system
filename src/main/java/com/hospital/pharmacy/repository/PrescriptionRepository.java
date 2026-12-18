package com.hospital.pharmacy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.pharmacy.entity.Prescription;
import com.hospital.pharmacy.entity.PrescriptionStatus;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long>{
	List<Prescription> findByPatientId(Long patientId);
	List<Prescription> findByDoctorId(Long doctorId);
	List<Prescription> findByStatus(PrescriptionStatus status);
	List<Prescription> findByDoctorIdAndStatus(Long doctorId, PrescriptionStatus status);
}
