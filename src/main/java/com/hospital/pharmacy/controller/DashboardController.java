package com.hospital.pharmacy.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hospital.pharmacy.entity.Staff;
import com.hospital.pharmacy.service.StaffService;

@Controller
public class DashboardController {

    private final StaffService staffService;

    public DashboardController(StaffService staffService) {
        this.staffService = staffService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        Staff staff = staffService.findStaffByEmail(authentication.getName()).orElseThrow(() ->new IllegalArgumentException("Staff member not found."));
        model.addAttribute("staff", staff);

        switch (staff.getRole()) {
            case ADMIN:
                return "admin-dashboard";

            case DOCTOR:
                return "doctor-dashboard";

            case PHARMACIST:
                return "pharmacist-dashboard";

            default:
                throw new IllegalStateException("Unknown staff role.");
        }
    }
}
