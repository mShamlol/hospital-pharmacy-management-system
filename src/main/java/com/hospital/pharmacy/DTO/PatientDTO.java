package com.hospital.pharmacy.DTO;

import java.time.LocalDate;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

public class PatientDTO {
	@NotBlank(message = "Name is required.")
	private String fullName;
	@Past(message = "Date of birth must be in the past.")
	@NotNull(message = "Date of birth is required.")
	private LocalDate dateOfBirth;
	@NotBlank(message = "Gender is required.")
	private String gender;
	@NotBlank(message = "Phone number is required.")
	private String phone;
	
	public PatientDTO() {}
	
	public PatientDTO(String fullName, LocalDate dateOfBirth, String gender, String phone) {
		this.fullName = fullName;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
		this.phone = phone;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
}
