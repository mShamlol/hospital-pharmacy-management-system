package com.hospital.pharmacy.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.pharmacy.entity.Staff;

public interface StaffRepository extends JpaRepository<Staff, Long> {
	Optional<Staff> findByEmail(String email);
}