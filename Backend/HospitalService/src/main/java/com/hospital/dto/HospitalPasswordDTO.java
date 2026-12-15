package com.hospital.dto;

import jakarta.validation.constraints.Size;


public class HospitalPasswordDTO {
	
	@Size(min = 8, message = "Old password must be at least 8 characters long")
    private String oldHospitalPwd; // Password for hospital login
	
	@Size(min = 8, message = "New password must be at least 8 characters long")
    private String newHospitalPwd; // Password for hospital login

	public String getOldHospitalPwd() {
		return oldHospitalPwd;
	}

	public void setOldHospitalPwd(String oldHospitalPwd) {
		this.oldHospitalPwd = oldHospitalPwd;
	}

	public String getNewHospitalPwd() {
		return newHospitalPwd;
	}

	public void setNewHospitalPwd(String newHospitalPwd) {
		this.newHospitalPwd = newHospitalPwd;
	}

	@Override
	public String toString() {
		return "HospitalPasswordDTO [oldHospitalPwd=" + oldHospitalPwd + ", newHospitalPwd=" + newHospitalPwd + "]";
	}

	public HospitalPasswordDTO(
			@Size(min = 8, message = "Old password must be at least 8 characters long") String oldHospitalPwd,
			@Size(min = 8, message = "New password must be at least 8 characters long") String newHospitalPwd) {
		super();
		this.oldHospitalPwd = oldHospitalPwd;
		this.newHospitalPwd = newHospitalPwd;
	}

	public HospitalPasswordDTO() {
		super();
	}
	
}
