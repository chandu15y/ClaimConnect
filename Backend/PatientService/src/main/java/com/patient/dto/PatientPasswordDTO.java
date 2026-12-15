package com.patient.dto;

import jakarta.validation.constraints.NotBlank;

public class PatientPasswordDTO {

	@NotBlank(message = "Patient old password is required")
	private String oldPatientPassword; // Password for patient login

	@NotBlank(message = "Patient new password is required")
	private String newPatientPassword; // Password for patient login

	public String getOldPatientPassword() {
		return oldPatientPassword;
	}

	public void setOldPatientPassword(String oldPatientPassword) {
		this.oldPatientPassword = oldPatientPassword;
	}

	public String getNewPatientPassword() {
		return newPatientPassword;
	}

	public void setNewPatientPassword(String newPatientPassword) {
		this.newPatientPassword = newPatientPassword;
	}

	@Override
	public String toString() {
		return "PatientPasswordDTO [oldPatientPassword=" + oldPatientPassword + ", newPatientPassword="
				+ newPatientPassword + "]";
	}

	public PatientPasswordDTO(@NotBlank(message = "Patient old password is required") String oldPatientPassword,
			@NotBlank(message = "Patient new password is required") String newPatientPassword) {
		super();
		this.oldPatientPassword = oldPatientPassword;
		this.newPatientPassword = newPatientPassword;
	}

	public PatientPasswordDTO() {
		super();
	}

}
