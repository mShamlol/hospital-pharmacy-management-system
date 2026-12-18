package com.hospital.pharmacy.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.hospital.pharmacy.entity.Staff;
import com.hospital.pharmacy.repository.StaffRepository;

@Service
public class CurrentUserService {

    private final StaffRepository staffRepository;

    public CurrentUserService(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }

    public Staff getCurrentStaff() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal().equals("anonymousUser")) {
            throw new IllegalStateException("No authenticated staff member.");
        }

        return staffRepository.findByEmail(authentication.getName()).orElseThrow(() -> new IllegalStateException("Authenticated staff member not found."));
    }
}
