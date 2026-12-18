package com.hospital.pharmacy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hospital.pharmacy.DTO.StaffDTO;
import com.hospital.pharmacy.entity.Staff;
import com.hospital.pharmacy.service.StaffService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/staff")
public class StaffController {
	private final StaffService staffService;
	
	public StaffController(StaffService staffService){
		this.staffService = staffService;
	}
	
	@GetMapping
	public String showStaffPage(Model model) {
		model.addAttribute("staffList", staffService.getAllStaff());
	    return "staff-list";
	}
	
	@GetMapping("/register")
	public String showRegisterForm(Model model) {
	    model.addAttribute("staffDTO", new StaffDTO());
	    return "register-staff";
	}
	
	@PostMapping("/register")
	public String registerStaff(@Valid @ModelAttribute StaffDTO staffDTO, BindingResult bResult, Model model){
		if(bResult.hasErrors()) {
			return "register-staff";
		}
		Staff staff = new Staff(staffDTO);
		try {
		    staffService.registerStaff(staff);
		} catch (IllegalArgumentException e) {
			bResult.reject("globalError", e.getMessage());
		    return "register-staff";
		}
		return "redirect:/staff";
	}
}
