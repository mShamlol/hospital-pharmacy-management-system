package com.hospital.pharmacy.entity;

import java.time.LocalDate;

import com.hospital.pharmacy.DTO.PatientDTO;

import jakarta.persistence.*;

@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @Column(nullable = false, length = 20)
    private String gender;

    @Column(length = 30)
    private String phone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "registered_by_doctor_id",
        nullable = false
    )
    private Staff registeredByDoctor;

    public Patient() {
    }

    public Patient(PatientDTO data) {

        fullName = data.getFullName();
        dateOfBirth = data.getDateOfBirth();
        gender = data.getGender();
        phone = data.getPhone();
    }

    public Long getId() {
        return id;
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

    public Staff getRegisteredByDoctor() {
        return registeredByDoctor;
    }

    public void setRegisteredByDoctor(Staff registeredByDoctor) {
        this.registeredByDoctor = registeredByDoctor;
    }
}
