package com.hospital.pharmacy.DTO;

import com.hospital.pharmacy.entity.StaffRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StaffDTO {
	@NotBlank(message = "Full name is required.")
	private String fullName;
	@NotBlank(message = "Email is required.")
	@Email(message = "Invalid email.")
	private String email;
	@NotBlank(message = "Staff must have a password.")
	private String password;
	@NotNull(message = "Staff must be assigned a role.")
	private StaffRole role;
	
	public StaffDTO() {}

	public StaffDTO(String fullName, String email, String password, StaffRole role) {
	    this.fullName = fullName;
	    this.email = email;
	    this.password = password;
	    this.role = role;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public StaffRole getRole() {
		return role;
	}

	public void setRole(StaffRole role) {
		this.role = role;
	}
}
