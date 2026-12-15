package com.claimrequest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

@Entity
public class ClaimRequest {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	long id;

	@Lob
	String synopsis;
	double price;
	long patientId;
	long hospitalId;
	long insuranceCompId;
	String status;

	@Lob
	String statusMessage;
	String lastUpdatedBy;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getSynopsis() {
		return synopsis;
	}

	public void setSynopsis(String synopsis) {
		this.synopsis = synopsis;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public long getPatientId() {
		return patientId;
	}

	public void setPatientId(long patientId) {
		this.patientId = patientId;
	}

	public long getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(long hospitalId) {
		this.hospitalId = hospitalId;
	}

	public long getInsuranceCompId() {
		return insuranceCompId;
	}

	public void setInsuranceCompId(long insuranceCompId) {
		this.insuranceCompId = insuranceCompId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatusMessage() {
		return statusMessage;
	}

	public void setStatusMessage(String statusMessage) {
		this.statusMessage = statusMessage;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	@Override
	public String toString() {
		return "ClaimRequest [id=" + id + ", synopsis=" + synopsis + ", price=" + price + ", patientId=" + patientId
				+ ", hospitalId=" + hospitalId + ", insuranceCompId=" + insuranceCompId + ", status=" + status
				+ ", statusMessage=" + statusMessage + ", lastUpdatedBy=" + lastUpdatedBy + "]";
	}

	public ClaimRequest(long id, String synopsis, double price, long patientId, long hospitalId, long insuranceCompId,
			String status, String statusMessage, String lastUpdatedBy) {
		super();
		this.id = id;
		this.synopsis = synopsis;
		this.price = price;
		this.patientId = patientId;
		this.hospitalId = hospitalId;
		this.insuranceCompId = insuranceCompId;
		this.status = status;
		this.statusMessage = statusMessage;
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public ClaimRequest() {
		super();
	}

}
