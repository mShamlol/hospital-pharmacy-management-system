package com.hospital.pharmacy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.pharmacy.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long>{
	boolean existsByPhone(String phone);
	boolean existsByPhoneAndIdNot(String phone, Long id);
}
