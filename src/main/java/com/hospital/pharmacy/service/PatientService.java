package com.hospital.pharmacy.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hospital.pharmacy.entity.OperationLog;
import com.hospital.pharmacy.entity.Patient;
import com.hospital.pharmacy.entity.Staff;
import com.hospital.pharmacy.entity.StaffRole;
import com.hospital.pharmacy.repository.PatientRepository;
import com.hospital.pharmacy.repository.StaffRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final StaffRepository staffRepository;
    private final OperationLogService operationLogService;

    public PatientService(
            PatientRepository patientRepository,
            StaffRepository staffRepository,
            OperationLogService operationLogService) {

        this.patientRepository = patientRepository;
        this.staffRepository = staffRepository;
        this.operationLogService = operationLogService;
    }

    public Patient registerPatient(Patient patient, Long doctorId) {

        if (patient == null)
            throw new IllegalArgumentException("Patient cannot be null.");

        if (doctorId == null)
            throw new IllegalArgumentException("Doctor ID cannot be null.");

        Staff doctor = staffRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Staff member not found."));

        if (doctor.getRole() != StaffRole.DOCTOR)
            throw new IllegalArgumentException("Only doctors can register patients.");

        if (patient.getPhone() == null || patient.getPhone().isBlank())
            throw new IllegalArgumentException("Phone number cannot be empty.");

        patient.setPhone(patient.getPhone().trim());

        if (patientRepository.existsByPhone(patient.getPhone()))
            throw new IllegalArgumentException("Phone number already registered.");

        patient.setRegisteredByDoctor(doctor);

        if (patient.getDateOfBirth() == null ||
                !patient.getDateOfBirth().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Date of birth must be in the past.");

        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Long patientId) {

        if (patientId == null)
            throw new IllegalArgumentException("Patient ID cannot be null.");

        return patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found."));
    }

    @Transactional
    public Patient updatePatient(Patient updatedDetails, Long patientId, Long doctorId) {

        if (updatedDetails == null)
            throw new IllegalArgumentException("Patient details cannot be null.");

        if (patientId == null)
            throw new IllegalArgumentException("Patient ID cannot be null.");

        if (doctorId == null)
            throw new IllegalArgumentException("Doctor ID cannot be null.");

        Staff doctor = staffRepository.findById(doctorId).orElseThrow(() -> new IllegalArgumentException("Staff member not found."));

        if (doctor.getRole() != StaffRole.DOCTOR)
            throw new IllegalArgumentException("Only doctors can edit patients.");

        Patient existingPatient = patientRepository.findById(patientId).orElseThrow(() -> new IllegalArgumentException("Patient not found."));

        if (updatedDetails.getFullName() == null || updatedDetails.getFullName().isBlank())
            throw new IllegalArgumentException("Patient name cannot be empty.");

        if (updatedDetails.getGender() == null || updatedDetails.getGender().isBlank())
            throw new IllegalArgumentException("Gender cannot be empty.");

        if (updatedDetails.getPhone() == null || updatedDetails.getPhone().isBlank())
            throw new IllegalArgumentException("Phone number cannot be empty.");

        if (updatedDetails.getDateOfBirth() == null || !updatedDetails.getDateOfBirth().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Date of birth must be in the past.");

        String phone = updatedDetails.getPhone().trim();

        if (patientRepository.existsByPhoneAndIdNot(phone, patientId))
            throw new IllegalArgumentException("Phone number already registered.");

        existingPatient.setFullName(updatedDetails.getFullName().trim());
        existingPatient.setDateOfBirth(updatedDetails.getDateOfBirth());
        existingPatient.setGender(updatedDetails.getGender().trim());
        existingPatient.setPhone(phone);

        Patient savedPatient = patientRepository.save(existingPatient);

        OperationLog log = new OperationLog();
        log.setActionType("PATIENT_UPDATED");
        log.setDetails("Doctor " + doctor.getFullName() + " updated patient ID " + savedPatient.getId() + " (" + savedPatient.getFullName() + ").");

        operationLogService.recordOperation(log, doctor);

        return savedPatient;
    }
}
