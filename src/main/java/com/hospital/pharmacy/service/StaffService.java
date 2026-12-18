package com.hospital.pharmacy.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hospital.pharmacy.entity.Staff;
import com.hospital.pharmacy.repository.StaffRepository;

@Service
public class StaffService {

    private final StaffRepository staffRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public StaffService(StaffRepository staffRepository, PasswordEncoder passwordEncoder, EmailService emailService) {
        this.staffRepository = staffRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    public Staff registerStaff(Staff staff) {

        if (staff == null) {
            throw new IllegalArgumentException("Staff cannot be null.");
        }
        if (staff.getEmail() == null || staff.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        staff.setEmail(staff.getEmail().trim().toLowerCase());
        if (staffRepository.findByEmail(staff.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered.");
        }
        if (staff.getPassword() == null || staff.getPassword().isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }
        staff.setPassword(passwordEncoder.encode(staff.getPassword()));
        Staff savedStaff = staffRepository.save(staff);
        emailService.sendWelcomeEmail(savedStaff);
        return savedStaff;
    }

    public Optional<Staff> findStaffByEmail(String email) {
        return staffRepository.findByEmail(email);
    }

    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }
}
