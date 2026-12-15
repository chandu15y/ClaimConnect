package com.insurancecompany.dto;

public class HospitalDTO {

	private Long hospitalId;
	private String hospitalName;
	private String hospitalEmail;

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

	@Override
	public String toString() {
		return "HospitalDTO [hospitalId=" + hospitalId + ", hospitalName=" + hospitalName + ", hospitalEmail="
				+ hospitalEmail + "]";
	}

	public HospitalDTO(Long hospitalId, String hospitalName, String hospitalEmail) {
		super();
		this.hospitalId = hospitalId;
		this.hospitalName = hospitalName;
		this.hospitalEmail = hospitalEmail;
	}

	public HospitalDTO() {
		super();
	}

}
