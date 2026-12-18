package com.hospital.pharmacy.entity;
import com.hospital.pharmacy.DTO.StaffDTO;

import jakarta.persistence.*;

@Entity
@Table(name = "staff")
public class Staff {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "full_name", nullable = false, length = 120)
	private String fullName;

	@Column(nullable = false, unique = true, length = 150)
	private String email;

	@Column(nullable = false, length = 255)
	private String password;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private StaffRole role;
	
	public Staff() {
	}

	public Staff(StaffDTO staff) {
	    fullName = staff.getFullName();
	    email = staff.getEmail();
	    password = staff.getPassword();
	    role = staff.getRole();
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
