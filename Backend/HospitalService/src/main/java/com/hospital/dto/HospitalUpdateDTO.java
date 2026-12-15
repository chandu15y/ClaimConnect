package com.hospital.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class HospitalUpdateDTO {

	@NotBlank(message = "Hospital name is required")
	private String hospitalName; // Name of the hospital

	@NotBlank(message = "Hospital password is required")
	@Size(min = 8, message = "Password must be at least 8 characters long")
	private String hospitalPwd; // Password for hospital login

	@Override
	public String toString() {
		return "HospitalUpdateDTO [hospitalName=" + hospitalName + ", hospitalPwd=" + hospitalPwd + "]";
	}

	public String getHospitalName() {
		return hospitalName;
	}

	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}

	public String getHospitalPwd() {
		return hospitalPwd;
	}

	public void setHospitalPwd(String hospitalPwd) {
		this.hospitalPwd = hospitalPwd;
	}

	public HospitalUpdateDTO(@NotBlank(message = "Hospital name is required") String hospitalName,
			@NotBlank(message = "Hospital password is required") @Size(min = 8, message = "Password must be at least 8 characters long") String hospitalPwd) {
		super();
		this.hospitalName = hospitalName;
		this.hospitalPwd = hospitalPwd;
	}

	public HospitalUpdateDTO() {
		super();
	}

}
