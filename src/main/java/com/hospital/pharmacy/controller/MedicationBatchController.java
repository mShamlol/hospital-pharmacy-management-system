package com.hospital.pharmacy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hospital.pharmacy.DTO.MedicationBatchDTO;
import com.hospital.pharmacy.entity.MedicationBatch;
import com.hospital.pharmacy.service.MedicationBatchService;
import com.hospital.pharmacy.service.MedicationService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/batch")
public class MedicationBatchController {
	private final MedicationBatchService medicationBatchService;
	private final MedicationService medicationService;
	
	public MedicationBatchController(MedicationBatchService medicationBatchService, MedicationService medicationService) {
		this.medicationBatchService = medicationBatchService;
		this.medicationService = medicationService;
	}
	
	@GetMapping
	public String showAllBatches(Model model) {
		model.addAttribute("batchlist",medicationBatchService.getAllMedicationBatches());
		return "medication-batch-list";
	}
	
	@GetMapping("/add")
	public String addBatchForm(Model model) {
		model.addAttribute("medicationBatchDTO",new MedicationBatchDTO());
		model.addAttribute("medicationlist",medicationService.getAllMedications());
		return "add-medication-batch";
	}
	
	@PostMapping("/add")
	public String addBatch(@Valid @ModelAttribute MedicationBatchDTO medicationBatchDTO, BindingResult bResult, Model model) {
		if (bResult.hasErrors()) {
			model.addAttribute("medicationlist", medicationService.getAllMedications());
		    return "add-medication-batch";
		}
		MedicationBatch medicationBatch = new MedicationBatch(medicationBatchDTO);
		try {
			medicationBatchService.addMedicationBatch(medicationBatch, medicationBatchDTO.getMedicationId());
		}catch (IllegalArgumentException e) {
			bResult.reject("globalError", e.getMessage());
		    model.addAttribute("medicationlist", medicationService.getAllMedications());
		    return "add-medication-batch";
		}
		return "redirect:/batch";
	}
}
