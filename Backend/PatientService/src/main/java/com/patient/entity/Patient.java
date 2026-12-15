package com.patient.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Patient {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long patientId; // Unique identifier for each patient

	@NotBlank(message = "Patient name is required")
	private String patientName; // Full name of the patient

	@NotBlank(message = "Patient email is required")
	@Email(message = "Invalid email format")
	@Column(unique = true)
	private String patientEmail; // Email address of the patient

	@NotBlank(message = "Patient password is required")
	private String patientPassword; // Password for patient login

	@NotNull(message = "Insurance company ID is required")
	private Long insuranceCompId; // Associated insurance company ID

	public Long getPatientId() {
		return patientId;
	}

	public void setPatientId(Long patientId) {
		this.patientId = patientId;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getPatientEmail() {
		return patientEmail;
	}

	public void setPatientEmail(String patientEmail) {
		this.patientEmail = patientEmail;
	}

	public String getPatientPassword() {
		return patientPassword;
	}

	public void setPatientPassword(String patientPassword) {
		this.patientPassword = patientPassword;
	}

	public Long getInsuranceCompId() {
		return insuranceCompId;
	}

	public void setInsuranceCompId(Long insuranceCompId) {
		this.insuranceCompId = insuranceCompId;
	}

	@Override
	public String toString() {
		return "Patient [patientId=" + patientId + ", patientName=" + patientName + ", patientEmail=" + patientEmail
				+ ", patientPassword=" + patientPassword + ", insuranceCompId=" + insuranceCompId + "]";
	}

	public Patient(Long patientId, @NotBlank(message = "Patient name is required") String patientName,
			@NotBlank(message = "Patient email is required") @Email(message = "Invalid email format") String patientEmail,
			@NotBlank(message = "Patient password is required") String patientPassword,
			@NotNull(message = "Insurance company ID is required") Long insuranceCompId) {
		super();
		this.patientId = patientId;
		this.patientName = patientName;
		this.patientEmail = patientEmail;
		this.patientPassword = patientPassword;
		this.insuranceCompId = insuranceCompId;
	}

	public Patient() {
		super();
	}

}
