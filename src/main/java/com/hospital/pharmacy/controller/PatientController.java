package com.hospital.pharmacy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hospital.pharmacy.DTO.PatientDTO;
import com.hospital.pharmacy.entity.Patient;
import com.hospital.pharmacy.service.CurrentUserService;
import com.hospital.pharmacy.service.PatientService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/patient")
public class PatientController {

    private final PatientService patientService;
    private final CurrentUserService currentUserService;

    public PatientController(
            PatientService patientService,
            CurrentUserService currentUserService) {

        this.patientService = patientService;
        this.currentUserService = currentUserService;
    }

    @GetMapping
    public String showPatientPage(Model model) {
        model.addAttribute("patientlist", patientService.getAllPatients());
        return "patient-list";
    }

    @GetMapping("/register")
    public String patientRegistrationForm(Model model) {
        model.addAttribute("patientDTO", new PatientDTO());
        return "register-patient";
    }

    @PostMapping("/register")
    public String registerPatient(@Valid @ModelAttribute PatientDTO patientDTO, BindingResult bResult, Model model) {
        if (bResult.hasErrors())
            return "register-patient";

        Patient patient = new Patient(patientDTO);

        try {
            patientService.registerPatient(patient, currentUserService.getCurrentStaff().getId());
        } catch (IllegalArgumentException e) {
            bResult.reject("globalError", e.getMessage());
            return "register-patient";
        }

        return "redirect:/patient";
    }

    @GetMapping("/edit/{id}")
    public String editPatientForm(@PathVariable Long id,Model model) {
        Patient patient = patientService.getPatientById(id);

        PatientDTO patientDTO = new PatientDTO(
                patient.getFullName(),
                patient.getDateOfBirth(),
                patient.getGender(),
                patient.getPhone());

        model.addAttribute("patientDTO", patientDTO);
        model.addAttribute("patientId", id);

        return "edit-patient";
    }

    @PostMapping("/edit/{id}")
    public String updatePatient(@PathVariable Long id, @Valid @ModelAttribute PatientDTO patientDTO, BindingResult bResult, Model model) {
        model.addAttribute("patientId", id);
        
        if (bResult.hasErrors())
            return "edit-patient";

        Patient updatedPatient = new Patient(patientDTO);

        try {
            patientService.updatePatient(updatedPatient, id, currentUserService.getCurrentStaff().getId());
        } catch (IllegalArgumentException e) {
            bResult.reject("globalError", e.getMessage());
            return "edit-patient";
        }

        return "redirect:/patient";
    }
}
