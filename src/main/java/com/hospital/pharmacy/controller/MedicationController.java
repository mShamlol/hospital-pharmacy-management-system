package com.hospital.pharmacy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hospital.pharmacy.DTO.MedicationDTO;
import com.hospital.pharmacy.entity.Medication;
import com.hospital.pharmacy.service.MedicationService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/medication")
public class MedicationController {
	private final MedicationService medicationService;
	
	public MedicationController(MedicationService medicationService) {
		this.medicationService = medicationService;
	}
	
	@GetMapping
	public String showAllMedication(Model model) {
		model.addAttribute("medicationlist",medicationService.getAllMedications());
		return "medication-list";
	}
	
	@GetMapping("/add")
	public String addMedicationForm(Model model) {
		model.addAttribute("medicationDTO",new MedicationDTO());
		return "add-medication";
	}
	
	@PostMapping("/add")
	public String addMedication(@Valid @ModelAttribute MedicationDTO medicationDTO,  BindingResult bResult, Model model){
		if(bResult.hasErrors()){
			return"add-medication";
		}
		Medication medication = new Medication(medicationDTO);
		try {
		    medicationService.addMedication(medication);
		} catch (IllegalArgumentException e) {
			bResult.reject("globalError", e.getMessage());
		    return "add-medication";
		}
		return "redirect:/medication";
	}
}
