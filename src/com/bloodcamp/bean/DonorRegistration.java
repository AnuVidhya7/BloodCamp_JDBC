package com.bloodcamp.bean;
public class DonorRegistration {
	private String registrationID;
	private java.sql.Date campDate;
	private String donorName;
	private int ageYears;
	private String gender;
	private String contactMobile;
	private String email;
	private String bloodGroup;
	private String selfDeclRecentIllness;
	private String selfDeclMedication;
	private String preferredArrivalSlot;
	private String registrationStatus;
	private java.sql.Timestamp createdTimestamp;
	private String cancellationReason;
	public String getRegistrationID() {
		return registrationID;
	}
	public void setRegistrationID(String registrationID) {
		this.registrationID = registrationID;
	}
	public java.sql.Date getCampDate() {
		return campDate;
	}
	public void setCampDate(java.sql.Date campDate) {
		this.campDate = campDate;
	}
	public String getDonorName() {
		return donorName;
	}
	public void setDonorName(String donorName) {
		this.donorName = donorName;
	}
	public int getAgeYears() {
		return ageYears;
	}
	public void setAgeYears(int ageYears) {
		this.ageYears = ageYears;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getContactMobile() {
		return contactMobile;
	}
	public void setContactMobile(String contactMobile) {
		this.contactMobile = contactMobile;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getBloodGroup() {
		return bloodGroup;
	}
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	public String getSelfDeclRecentIllness() {
		return selfDeclRecentIllness;
	}
	public void setSelfDeclRecentIllness(String selfDeclRecentIllness) {
		this.selfDeclRecentIllness = selfDeclRecentIllness;
	}
	public String getSelfDeclMedication() {
		return selfDeclMedication;
	}
	public void setSelfDeclMedication(String selfDeclMedication) {
		this.selfDeclMedication = selfDeclMedication;
	}
	public String getPreferredArrivalSlot() {
		return preferredArrivalSlot;
	}
	public void setPreferredArrivalSlot(String preferredArrivalSlot) {
		this.preferredArrivalSlot = preferredArrivalSlot;
	}
	public String getRegistrationStatus() {
		return registrationStatus;
	}
	public void setRegistrationStatus(String registrationStatus) {
		this.registrationStatus = registrationStatus;
	}
	public java.sql.Timestamp getCreatedTimestamp() {
		return createdTimestamp;
	}
	public void setCreatedTimestamp(java.sql.Timestamp createdTimestamp) {
		this.createdTimestamp = createdTimestamp;
	}
	public String getCancellationReason() {
		return cancellationReason;
	}
	public void setCancellationReason(String cancellationReason) {
		this.cancellationReason = cancellationReason;
	}
	
	
}
