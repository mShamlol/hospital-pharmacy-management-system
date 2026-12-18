package com.hospital.pharmacy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.pharmacy.entity.Patient;
import com.hospital.pharmacy.entity.Prescription;
import com.hospital.pharmacy.entity.PrescriptionStatus;
import com.hospital.pharmacy.entity.Staff;
import com.hospital.pharmacy.entity.StaffRole;
import com.hospital.pharmacy.repository.PatientRepository;
import com.hospital.pharmacy.repository.PrescriptionItemRepository;
import com.hospital.pharmacy.repository.PrescriptionRepository;
import com.hospital.pharmacy.repository.StaffRepository;

@Service
public class PrescriptionService {
	private final PrescriptionRepository prescriptionRepository;
	private final StaffRepository staffRepository;
	private final PatientRepository patientRepository;
	private final PrescriptionItemRepository prescriptionItemRepository;
	
	public PrescriptionService(PrescriptionRepository prescriptionRepository, StaffRepository staffRepository, PatientRepository patientRepository, PrescriptionItemRepository prescriptionItemRepository) {
		this.prescriptionRepository = prescriptionRepository;
		this.staffRepository = staffRepository;
		this.patientRepository = patientRepository;
		this.prescriptionItemRepository = prescriptionItemRepository;
	}
	
	public Prescription addPrescription(Prescription prescription, Long doctorId, Long patientId) {
		if(prescription == null){
			throw new IllegalArgumentException("Prescription can't be null.");
		}
		if(doctorId == null){
			throw new IllegalArgumentException("Must specify a doctor.");
		}
		Staff doctor = staffRepository.findById(doctorId).orElseThrow(() -> new IllegalArgumentException("Staff member not found."));
		if(doctor.getRole() != StaffRole.DOCTOR) {
			throw new IllegalArgumentException("Only doctors can add prescriptions.");
		}
		prescription.setDoctor(doctor);
		if(patientId == null){
			throw new IllegalArgumentException("Must specify a patient.");
		}
		Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new IllegalArgumentException("Patient not found."));
		prescription.setPatient(patient);
		prescription.setStatus(PrescriptionStatus.PENDING);
		return prescriptionRepository.save(prescription);
	}
	
	public Prescription cancelPrescription(Long prescriptionId) {
		if(prescriptionId == null){
			throw new IllegalArgumentException("Prescription ID can't be null.");
		}
		Prescription prescription = prescriptionRepository.findById(prescriptionId).orElseThrow(() -> new IllegalArgumentException("Prescription not found."));
		if(prescription.getStatus() == PrescriptionStatus.CANCELLED){
			throw new IllegalArgumentException("Prescription is already cancelled.");
		}
		if(prescription.getStatus() == PrescriptionStatus.DISPENSED){
			throw new IllegalArgumentException("Prescription is already dispensed.");
		}
		prescription.setStatus(PrescriptionStatus.CANCELLED);
		return prescriptionRepository.save(prescription);
	}
	
	public Prescription completePrescription(Long prescriptionId) {
		if(prescriptionId == null){
			throw new IllegalArgumentException("Prescription ID can't be null.");
		}
		Prescription prescription = prescriptionRepository.findById(prescriptionId).orElseThrow(() -> new IllegalArgumentException("Prescription not found."));
		if(!prescriptionItemRepository.findByPrescriptionIdAndDispensedAtIsNull(prescriptionId).isEmpty()){
			throw new IllegalArgumentException("Prescription isn't fully dispensed.");
		}
		if(prescription.getStatus() == PrescriptionStatus.CANCELLED){
			throw new IllegalArgumentException("Prescription is cancelled.");
		}
		if(prescription.getStatus() == PrescriptionStatus.DISPENSED){
			throw new IllegalArgumentException("Prescription is already dispensed.");
		}
		if(prescriptionItemRepository.findByPrescriptionId(prescriptionId).isEmpty()){
		    throw new IllegalArgumentException("Prescription has no items.");
		}
		prescription.setStatus(PrescriptionStatus.DISPENSED); 
		return prescriptionRepository.save(prescription);
	}
	
	public List<Prescription> getAllPrescriptions(){
		return prescriptionRepository.findAll();
	}
	
	public Prescription getPrescriptionById(Long prescriptionId) {
	    return prescriptionRepository.findById(prescriptionId).orElseThrow(() -> new IllegalArgumentException("Prescription not found."));
	}
}
