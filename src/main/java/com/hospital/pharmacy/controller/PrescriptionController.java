package com.hospital.pharmacy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hospital.pharmacy.DTO.PrescriptionDTO;
import com.hospital.pharmacy.entity.Prescription;
import com.hospital.pharmacy.service.CurrentUserService;
import com.hospital.pharmacy.service.PatientService;
import com.hospital.pharmacy.service.PrescriptionItemService;
import com.hospital.pharmacy.service.PrescriptionService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/prescription")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;
    private final PatientService patientService;
    private final PrescriptionItemService prescriptionItemService;
    private final CurrentUserService currentUserService;

    public PrescriptionController(
            PrescriptionService prescriptionService,
            PatientService patientService,
            PrescriptionItemService prescriptionItemService,
            CurrentUserService currentUserService) {
        this.prescriptionService = prescriptionService;
        this.patientService = patientService;
        this.prescriptionItemService = prescriptionItemService;
        this.currentUserService = currentUserService;
    }

    @GetMapping
    public String getAllPrescriptions(Model model) {
        model.addAttribute("prescriptionlist",
                prescriptionService.getAllPrescriptions());
        return "prescription-list";
    }

    @GetMapping("/add")
    public String addPrescriptionForm(Model model) {
        model.addAttribute("prescriptionDTO", new PrescriptionDTO());
        model.addAttribute("patientlist", patientService.getAllPatients());
        return "add-prescription";
    }

    @PostMapping("/add")
    public String addPrescription(@Valid @ModelAttribute PrescriptionDTO prescriptionDTO, BindingResult bResult, Model model) {
        if (bResult.hasErrors()) {
            model.addAttribute("patientlist", patientService.getAllPatients());
            return "add-prescription";
        }

        try {
            Prescription prescription = new Prescription();
            prescriptionService.addPrescription(prescription, currentUserService.getCurrentStaff().getId(), prescriptionDTO.getPatientId());
        } catch (IllegalArgumentException e) {
        	bResult.reject("globalError", e.getMessage());
            model.addAttribute("patientlist", patientService.getAllPatients());
            return "add-prescription";
        }

        return "redirect:/prescription";
    }

    @GetMapping("/{id}")
    public String showPrescriptionDetails(@PathVariable Long id, Model model) {
        Prescription prescription = prescriptionService.getPrescriptionById(id);
        model.addAttribute("prescription", prescription);
        model.addAttribute("itemlist", prescriptionItemService.getItemsByPrescriptionId(id));
        return "prescription-details";
    }
}
