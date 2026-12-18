package com.hospital.pharmacy.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hospital.pharmacy.entity.Medication;
import com.hospital.pharmacy.entity.MedicationBatch;
import com.hospital.pharmacy.entity.OperationLog;
import com.hospital.pharmacy.entity.Prescription;
import com.hospital.pharmacy.entity.PrescriptionItem;
import com.hospital.pharmacy.entity.PrescriptionItemId;
import com.hospital.pharmacy.entity.PrescriptionStatus;
import com.hospital.pharmacy.entity.Staff;
import com.hospital.pharmacy.entity.StaffRole;
import com.hospital.pharmacy.repository.MedicationBatchRepository;
import com.hospital.pharmacy.repository.MedicationRepository;
import com.hospital.pharmacy.repository.PrescriptionItemRepository;
import com.hospital.pharmacy.repository.PrescriptionRepository;
import com.hospital.pharmacy.repository.StaffRepository;

@Service
public class PrescriptionItemService {
	private final PrescriptionItemRepository prescriptionItemRepository;
	private final PrescriptionRepository prescriptionRepository;
	private final StaffRepository staffRepository;
	private final MedicationRepository medicationRepository;
	private final MedicationBatchRepository medicationBatchRepository;
	private final OperationLogService operationLogService;
	
	public PrescriptionItemService(PrescriptionItemRepository prescriptionItemRepository, PrescriptionRepository prescriptionRepository, StaffRepository staffRepository, MedicationRepository medicationRepository, MedicationBatchRepository medicationBatchRepository, OperationLogService operationLogService){
		this.prescriptionItemRepository = prescriptionItemRepository;
		this.prescriptionRepository = prescriptionRepository;
		this.staffRepository = staffRepository;
		this.medicationRepository = medicationRepository;
		this.medicationBatchRepository = medicationBatchRepository;
		this.operationLogService = operationLogService;
	}
	
	public PrescriptionItem addPrescriptionItem(PrescriptionItem item, Long prescriptionId, Long medicationId) {
		if(item == null){
		    throw new IllegalArgumentException("Prescription item can't be null.");
		}
		if(prescriptionId == null){
			throw new IllegalArgumentException("Must specify a prescription.");
		}
		Prescription prescription = prescriptionRepository.findById(prescriptionId).orElseThrow(() -> new IllegalArgumentException("Prescription not found."));
		if(prescription.getStatus() == PrescriptionStatus.CANCELLED){
			throw new IllegalArgumentException("Prescription is cancelled.");
		}
		if(prescription.getStatus() == PrescriptionStatus.DISPENSED){
			throw new IllegalArgumentException("Prescription is already dispensed.");
		}
		item.setPrescription(prescription);
		if(medicationId == null){
			throw new IllegalArgumentException("Must specify a medication.");
		}
		Medication medication = medicationRepository.findById(medicationId).orElseThrow(() -> new IllegalArgumentException("Medication not found."));
		item.setMedication(medication);
		PrescriptionItemId itemId = new PrescriptionItemId(prescriptionId, medicationId);
		if(prescriptionItemRepository.findById(itemId).isPresent()){
			throw new IllegalArgumentException("This medication is already prescriped in this prescription.");
		}
		if(item.getQuantity() < 1){
			throw new IllegalArgumentException("Medication quantity must be at least 1.");
		}
		return prescriptionItemRepository.save(item);
	}
	
	@Transactional
	public PrescriptionItem dispensePrescriptionItem(PrescriptionItemId itemId, Long pharmacistId, Long batchId){
		if(itemId == null){
		    throw new IllegalArgumentException("Prescription item can't be null.");
		}
		PrescriptionItem item = prescriptionItemRepository.findById(itemId).orElseThrow(() -> new IllegalArgumentException("Item not found."));
		if(batchId == null){
		    throw new IllegalArgumentException("Must specify a batch.");
		}
		MedicationBatch medicationBatch = medicationBatchRepository.findById(batchId).orElseThrow(() -> new IllegalArgumentException("Batch not found."));
		if(!item.getMedication().getId().equals(medicationBatch.getMedication().getId())) {
			throw new IllegalArgumentException("This batch doesn't belong to specified medication.");
		}
		if(item.getQuantity() > medicationBatch.getStockQuantity()){
			throw new IllegalArgumentException("Insufficient stock please restock.");
		}
		if(!medicationBatch.getExpiryDate().isAfter(LocalDate.now())) {
		    throw new IllegalArgumentException("Medication batch has expired.");
		}
		if(pharmacistId == null){
			throw new IllegalArgumentException("Must specify a pharmacist.");
		}
		Staff pharmacist = staffRepository.findById(pharmacistId).orElseThrow(() -> new IllegalArgumentException("Pharmacist not found."));
		if(pharmacist.getRole() != StaffRole.PHARMACIST){
			throw new IllegalArgumentException("Only pharmacists can dispense medications.");
		}
		if(item.getPrescription().getStatus() == PrescriptionStatus.CANCELLED){
			throw new IllegalArgumentException("Prescription is cancelled.");
		}
		if(item.getPrescription().getStatus() == PrescriptionStatus.DISPENSED){
			throw new IllegalArgumentException("Prescription is already dispensed.");
		}
		if(item.getDispensedAt() != null){
			throw new IllegalArgumentException("Item already dispensed.");
		}
		item.setBatch(medicationBatch);
		item.setPharmacist(pharmacist);
		item.setDispensedAt(LocalDateTime.now());
		medicationBatch.setStockQuantity(medicationBatch.getStockQuantity() - item.getQuantity());
		medicationBatchRepository.save(medicationBatch);
		
		Long prescriptionId = item.getPrescription().getId();
		if (prescriptionItemRepository.findByPrescriptionIdAndDispensedAtIsNull(prescriptionId).isEmpty()){
		    Prescription prescription = item.getPrescription();
		    prescription.setStatus(PrescriptionStatus.DISPENSED);
		    prescriptionRepository.save(prescription);
		}
		OperationLog dispense = new OperationLog();
		dispense.setQuantityChange(-item.getQuantity());
		dispense.setActionType("MEDICATION_DISPENSED");
		dispense.setDetails(pharmacist.getFullName() +" dispensed " + item.getMedication().getName() +" from batch " + medicationBatch.getBatchNumber() +" for prescription " + prescriptionId);
		operationLogService.recordOperation(dispense, pharmacist);
		return prescriptionItemRepository.save(item);
	}
	

	@Transactional
	public PrescriptionItem updatePrescriptionItem(
	        PrescriptionItemId itemId,
	        int quantity,
	        String dosageInstructions,
	        Long doctorId) {
	
	    if (itemId == null)
	        throw new IllegalArgumentException("Prescription item ID cannot be null.");
	
	    if (quantity < 1)
	        throw new IllegalArgumentException("Medication quantity must be at least 1.");
	
	    if (dosageInstructions == null || dosageInstructions.isBlank())
	        throw new IllegalArgumentException("Dosage instructions cannot be empty.");
	
	    if (doctorId == null)
	        throw new IllegalArgumentException("Doctor ID cannot be null.");
	
	    Staff doctor = staffRepository.findById(doctorId)
	            .orElseThrow(() -> new IllegalArgumentException("Staff member not found."));
	
	    if (doctor.getRole() != StaffRole.DOCTOR)
	        throw new IllegalArgumentException("Only doctors can edit prescription items.");
	
	    PrescriptionItem item = prescriptionItemRepository.findById(itemId)
	            .orElseThrow(() -> new IllegalArgumentException("Prescription item not found."));
	
	    if (item.getPrescription().getStatus() != PrescriptionStatus.PENDING)
	        throw new IllegalArgumentException("Only pending prescriptions can be edited.");
	
	    if (item.getDispensedAt() != null)
	        throw new IllegalArgumentException("A dispensed item cannot be edited.");
	
	    item.setQuantity(quantity);
	    item.setDosageInstructions(dosageInstructions.trim());
	
	    PrescriptionItem savedItem = prescriptionItemRepository.save(item);
	
	    OperationLog log = new OperationLog();
	    log.setActionType("PRESCRIPTION_ITEM_UPDATED");
	    log.setDetails(doctor.getFullName()
	            + " updated " + item.getMedication().getName()
	            + " in prescription " + item.getPrescription().getId()
	            + ". New quantity: " + quantity + ".");
	
	    operationLogService.recordOperation(log, doctor);
	
	    return savedItem;
	}
	
	@Transactional
	public void deletePrescriptionItem(PrescriptionItemId itemId, Long doctorId) {
	
	    if (itemId == null)
	        throw new IllegalArgumentException("Prescription item ID cannot be null.");
	
	    if (doctorId == null)
	        throw new IllegalArgumentException("Doctor ID cannot be null.");
	
	    Staff doctor = staffRepository.findById(doctorId)
	            .orElseThrow(() -> new IllegalArgumentException("Staff member not found."));
	
	    if (doctor.getRole() != StaffRole.DOCTOR)
	        throw new IllegalArgumentException("Only doctors can delete prescription items.");
	
	    PrescriptionItem item = prescriptionItemRepository.findById(itemId)
	            .orElseThrow(() -> new IllegalArgumentException("Prescription item not found."));
	
	    if (item.getPrescription().getStatus() != PrescriptionStatus.PENDING)
	        throw new IllegalArgumentException("Only items in pending prescriptions can be deleted.");
	
	    if (item.getDispensedAt() != null)
	        throw new IllegalArgumentException("A dispensed item cannot be deleted.");
	
	    String medicationName = item.getMedication().getName();
	    Long prescriptionId = item.getPrescription().getId();
	
	    prescriptionItemRepository.delete(item);
	
	    OperationLog log = new OperationLog();
	    log.setActionType("PRESCRIPTION_ITEM_DELETED");
	    log.setDetails(doctor.getFullName()
	            + " deleted " + medicationName
	            + " from prescription " + prescriptionId + ".");
	
	    operationLogService.recordOperation(log, doctor);
	}
	
	public List<PrescriptionItem> getItemsByPrescriptionId(Long prescriptionId) {
	    return prescriptionItemRepository.findByPrescriptionId(prescriptionId);
	}
}
