package com.insurancecompany.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class InsuranceCompanyPasswordDTO {
	@NotBlank(message = "Insurance company old password is required")
	@Size(min = 8, message = "Password must be at least 8 characters long")
	private String oldInsuranceCompPwd; // Password for insurance company login

	@NotBlank(message = "Insurance company new password is required")
	@Size(min = 8, message = "Password must be at least 8 characters long")
	private String newInsuranceCompPwd; // Password for insurance company login

	public String getOldInsuranceCompPwd() {
		return oldInsuranceCompPwd;
	}

	public void setOldInsuranceCompPwd(String oldInsuranceCompPwd) {
		this.oldInsuranceCompPwd = oldInsuranceCompPwd;
	}

	public String getNewInsuranceCompPwd() {
		return newInsuranceCompPwd;
	}

	public void setNewInsuranceCompPwd(String newInsuranceCompPwd) {
		this.newInsuranceCompPwd = newInsuranceCompPwd;
	}

	@Override
	public String toString() {
		return "InsuranceCompanyPasswordDTO [oldInsuranceCompPwd=" + oldInsuranceCompPwd + ", newInsuranceCompPwd="
				+ newInsuranceCompPwd + "]";
	}

	public InsuranceCompanyPasswordDTO(
			@NotBlank(message = "Insurance company old password is required") @Size(min = 8, message = "Password must be at least 8 characters long") String oldInsuranceCompPwd,
			@NotBlank(message = "Insurance company new password is required") @Size(min = 8, message = "Password must be at least 8 characters long") String newInsuranceCompPwd) {
		super();
		this.oldInsuranceCompPwd = oldInsuranceCompPwd;
		this.newInsuranceCompPwd = newInsuranceCompPwd;
	}

	public InsuranceCompanyPasswordDTO() {
		super();
	}

}
