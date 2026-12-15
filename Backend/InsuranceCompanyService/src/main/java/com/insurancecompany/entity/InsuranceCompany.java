package com.insurancecompany.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity

public class InsuranceCompany {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long insuranceCompId; // Unique identifier for the insurance company

	@NotBlank(message = "Insurance company name is required")
	private String insuranceCompName; // Name of the insurance company

	@Column(unique = true)
	@NotBlank(message = "Insurance company email is required")
	@Email(message = "Invalid email format")
	private String insuranceCompEmail; // Email address of the insurance company

	@NotBlank(message = "Insurance company password is required")
	@Size(min = 8, message = "Password must be at least 8 characters long")
	private String insuranceCompPwd; // Password for insurance company login

	public Long getInsuranceCompId() {
		return insuranceCompId;
	}

	public void setInsuranceCompId(Long insuranceCompId) {
		this.insuranceCompId = insuranceCompId;
	}

	public String getInsuranceCompName() {
		return insuranceCompName;
	}

	public void setInsuranceCompName(String insuranceCompName) {
		this.insuranceCompName = insuranceCompName;
	}

	public String getInsuranceCompEmail() {
		return insuranceCompEmail;
	}

	public void setInsuranceCompEmail(String insuranceCompEmail) {
		this.insuranceCompEmail = insuranceCompEmail;
	}

	public String getInsuranceCompPwd() {
		return insuranceCompPwd;
	}

	public void setInsuranceCompPwd(String insuranceCompPwd) {
		this.insuranceCompPwd = insuranceCompPwd;
	}

	@Override
	public String toString() {
		return "InsuranceCompany [insuranceCompId=" + insuranceCompId + ", insuranceCompName=" + insuranceCompName
				+ ", insuranceCompEmail=" + insuranceCompEmail + ", insuranceCompPwd=" + insuranceCompPwd + "]";
	}

	public InsuranceCompany(Long insuranceCompId,
			@NotBlank(message = "Insurance company name is required") String insuranceCompName,
			@NotBlank(message = "Insurance company email is required") @Email(message = "Invalid email format") String insuranceCompEmail,
			@NotBlank(message = "Insurance company password is required") @Size(min = 8, message = "Password must be at least 8 characters long") String insuranceCompPwd) {
		super();
		this.insuranceCompId = insuranceCompId;
		this.insuranceCompName = insuranceCompName;
		this.insuranceCompEmail = insuranceCompEmail;
		this.insuranceCompPwd = insuranceCompPwd;
	}

	public InsuranceCompany() {
		super();
	}

}
