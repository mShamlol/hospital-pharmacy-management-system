package com.hospital.pharmacy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hospital.pharmacy.DTO.DispenseDTO;
import com.hospital.pharmacy.entity.PrescriptionItemId;
import com.hospital.pharmacy.service.CurrentUserService;
import com.hospital.pharmacy.service.MedicationBatchService;
import com.hospital.pharmacy.service.PrescriptionItemService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/dispense")
public class DispenseController {

    private final PrescriptionItemService prescriptionItemService;
    private final MedicationBatchService medicationBatchService;
    private final CurrentUserService currentUserService;

    public DispenseController(PrescriptionItemService prescriptionItemService, MedicationBatchService medicationBatchService, CurrentUserService currentUserService){
        this.prescriptionItemService = prescriptionItemService;
        this.medicationBatchService = medicationBatchService;
        this.currentUserService = currentUserService;
    }

    @GetMapping("/{prescriptionId}/{medicationId}")
    public String showDispenseForm(@PathVariable Long prescriptionId, @PathVariable Long medicationId, Model model) {
        DispenseDTO dispenseDTO = new DispenseDTO();
        dispenseDTO.setPrescriptionId(prescriptionId);
        dispenseDTO.setMedicationId(medicationId);

        model.addAttribute("dispenseDTO", dispenseDTO);
        loadFormData(dispenseDTO, model);

        return "dispense-item";
    }

    @PostMapping
    public String dispenseItem(@Valid @ModelAttribute DispenseDTO dispenseDTO, BindingResult bResult, Model model) {
        if (bResult.hasErrors()) {
            loadFormData(dispenseDTO, model);
            return "dispense-item";
        }

        try {
            PrescriptionItemId itemId = new PrescriptionItemId();
            itemId.setPrescriptionId(dispenseDTO.getPrescriptionId());
            itemId.setMedicationId(dispenseDTO.getMedicationId());

            prescriptionItemService.dispensePrescriptionItem(itemId, currentUserService.getCurrentStaff().getId(), dispenseDTO.getBatchId());
        } catch (IllegalArgumentException e) {
        	bResult.reject("globalError", e.getMessage());
            loadFormData(dispenseDTO, model);
            return "dispense-item";
        }
        return "redirect:/prescription/" + dispenseDTO.getPrescriptionId();
    }

    private void loadFormData(DispenseDTO dispenseDTO, Model model) {
        model.addAttribute("batchlist", medicationBatchService.getAvailableBatches(dispenseDTO.getMedicationId()));
    }
}
