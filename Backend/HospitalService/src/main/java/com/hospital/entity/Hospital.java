package com.hospital.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity

public class Hospital {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long hospitalId; // Unique identifier for the hospital

	@NotBlank(message = "Hospital name is required")
	private String hospitalName; // Name of the hospital

	@Column(unique = true)
	@NotBlank(message = "Hospital email is required")
	@Email(message = "Invalid email format")
	private String hospitalEmail; // Email address of the hospital

	@NotBlank(message = "Hospital password is required")
	@Size(min = 8, message = "Password must be at least 8 characters long")
	private String hospitalPwd; // Password for hospital login

	public Hospital() {
		super();
	}

	public Hospital(Long hospitalId, @NotBlank(message = "Hospital name is required") String hospitalName,
			@NotBlank(message = "Hospital email is required") @Email(message = "Invalid email format") String hospitalEmail,
			@NotBlank(message = "Hospital password is required") @Size(min = 8, message = "Password must be at least 8 characters long") String hospitalPwd) {
		super();
		this.hospitalId = hospitalId;
		this.hospitalName = hospitalName;
		this.hospitalEmail = hospitalEmail;
		this.hospitalPwd = hospitalPwd;
	}

	@Override
	public String toString() {
		return "Hospital [hospitalId=" + hospitalId + ", hospitalName=" + hospitalName + ", hospitalEmail="
				+ hospitalEmail + ", hospitalPwd=" + hospitalPwd + "]";
	}

	public Long getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Long hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getHospitalName() {
		return hospitalName;
	}

	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}

	public String getHospitalEmail() {
		return hospitalEmail;
	}

	public void setHospitalEmail(String hospitalEmail) {
		this.hospitalEmail = hospitalEmail;
	}

	public String getHospitalPwd() {
		return hospitalPwd;
	}

	public void setHospitalPwd(String hospitalPwd) {
		this.hospitalPwd = hospitalPwd;
	}

}
