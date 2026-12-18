package com.hospital.pharmacy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hospital.pharmacy.DTO.PrescriptionItemDTO;
import com.hospital.pharmacy.entity.PrescriptionItem;
import com.hospital.pharmacy.entity.PrescriptionItemId;
import com.hospital.pharmacy.service.CurrentUserService;
import com.hospital.pharmacy.service.MedicationService;
import com.hospital.pharmacy.service.PrescriptionItemService;
import com.hospital.pharmacy.service.PrescriptionService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/prescription-item")
public class PrescriptionItemController {

    private final PrescriptionItemService prescriptionItemService;
    private final PrescriptionService prescriptionService;
    private final MedicationService medicationService;
    private final CurrentUserService currentUserService;

    public PrescriptionItemController(
            PrescriptionItemService prescriptionItemService,
            PrescriptionService prescriptionService,
            MedicationService medicationService,
            CurrentUserService currentUserService) {

        this.prescriptionItemService = prescriptionItemService;
        this.prescriptionService = prescriptionService;
        this.medicationService = medicationService;
        this.currentUserService = currentUserService;
    }

    @GetMapping("/add")
    public String addPrescriptionItemForm(Model model) {
        model.addAttribute("prescriptionItemDTO", new PrescriptionItemDTO());
        model.addAttribute("prescriptionlist", prescriptionService.getAllPrescriptions());
        model.addAttribute("medicationlist", medicationService.getAllMedications());
        return "add-prescription-item";
    }

    @PostMapping("/add")
    public String addPrescriptionItem(@Valid @ModelAttribute PrescriptionItemDTO prescriptionItemDTO, BindingResult bResult, Model model) {
        if (bResult.hasErrors()) {
            model.addAttribute("medicationlist", medicationService.getAllMedications());
            model.addAttribute("prescriptionlist", prescriptionService.getAllPrescriptions());
            return "add-prescription-item";
        }

        PrescriptionItem prescriptionItem = new PrescriptionItem(prescriptionItemDTO);

        try {
            prescriptionItemService.addPrescriptionItem(
                    prescriptionItem,
                    prescriptionItemDTO.getPrescriptionId(),
                    prescriptionItemDTO.getMedicationId());

        } catch (IllegalArgumentException e) {
            bResult.reject("globalError", e.getMessage());
            model.addAttribute("medicationlist", medicationService.getAllMedications());
            model.addAttribute("prescriptionlist", prescriptionService.getAllPrescriptions());
            return "add-prescription-item";
        }

        return "redirect:/prescription";
    }

    @GetMapping("/edit/{prescriptionId}/{medicationId}")
    public String editPrescriptionItemForm(@PathVariable Long prescriptionId, @PathVariable Long medicationId, Model model) {
        PrescriptionItemId itemId = new PrescriptionItemId(prescriptionId, medicationId);

        PrescriptionItem item = prescriptionItemService.getItemsByPrescriptionId(prescriptionId)
                .stream()
                .filter(i -> i.getMedication().getId().equals(medicationId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Prescription item not found."));

        PrescriptionItemDTO dto = new PrescriptionItemDTO(item.getQuantity(), item.getDosageInstructions(), prescriptionId, medicationId);

        model.addAttribute("prescriptionItemDTO", dto);
        model.addAttribute("prescriptionId", prescriptionId);
        model.addAttribute("medicationId", medicationId);

        return "edit-prescription-item";
    }

    @PostMapping("/edit/{prescriptionId}/{medicationId}")
    public String updatePrescriptionItem(@PathVariable Long prescriptionId, @PathVariable Long medicationId, @Valid @ModelAttribute PrescriptionItemDTO prescriptionItemDTO, BindingResult bResult, Model model){

        model.addAttribute("prescriptionId", prescriptionId);
        model.addAttribute("medicationId", medicationId);

        if (bResult.hasErrors())
            return "edit-prescription-item";

        PrescriptionItemId itemId = new PrescriptionItemId(prescriptionId, medicationId);

        try {
            prescriptionItemService.updatePrescriptionItem(itemId, prescriptionItemDTO.getQuantity(), prescriptionItemDTO.getDosageInstructions(), currentUserService.getCurrentStaff().getId());
        } catch (IllegalArgumentException e) {
            bResult.reject("globalError", e.getMessage());
            return "edit-prescription-item";
        }

        return "redirect:/prescription/" + prescriptionId;
    }

    @PostMapping("/delete/{prescriptionId}/{medicationId}")
    public String deletePrescriptionItem(@PathVariable Long prescriptionId, @PathVariable Long medicationId) {
        PrescriptionItemId itemId = new PrescriptionItemId(prescriptionId, medicationId);
        prescriptionItemService.deletePrescriptionItem(itemId, currentUserService.getCurrentStaff().getId());
        return "redirect:/prescription/" + prescriptionId;
    }
}
