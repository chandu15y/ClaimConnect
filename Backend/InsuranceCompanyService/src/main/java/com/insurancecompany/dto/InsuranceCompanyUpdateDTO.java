package com.insurancecompany.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class InsuranceCompanyUpdateDTO {
	@NotBlank(message = "Insurance company name is required")
	private String insuranceCompName;
	@NotBlank(message = "Insurance company password is required")
	@Size(min = 8, message = "Password must be at least 8 characters long")
	private String insuranceCompPwd; // Password for insurance company login

	public String getInsuranceCompName() {
		return insuranceCompName;
	}

	public void setInsuranceCompName(String insuranceCompName) {
		this.insuranceCompName = insuranceCompName;
	}

	public String getInsuranceCompPwd() {
		return insuranceCompPwd;
	}

	public void setInsuranceCompPwd(String insuranceCompPwd) {
		this.insuranceCompPwd = insuranceCompPwd;
	}

	@Override
	public String toString() {
		return "InsuranceCompanyUpdateDTO [insuranceCompName=" + insuranceCompName + ", insuranceCompPwd="
				+ insuranceCompPwd + "]";
	}

	public InsuranceCompanyUpdateDTO(@NotBlank(message = "Insurance company name is required") String insuranceCompName,
			@NotBlank(message = "Insurance company password is required") @Size(min = 8, message = "Password must be at least 8 characters long") String insuranceCompPwd) {
		super();
		this.insuranceCompName = insuranceCompName;
		this.insuranceCompPwd = insuranceCompPwd;
	}

	public InsuranceCompanyUpdateDTO() {
		super();
	}

}
