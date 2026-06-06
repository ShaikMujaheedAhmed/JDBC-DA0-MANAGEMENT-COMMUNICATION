package com.mujaheed.jdbc.entity;

public class Employee {
	
	private int employeeId;
	private String firstName;
	private String lastName;
	private String dateOfJoining;
	private String emailAddress;
	private String mobileNumber;
	public Employee(int employeeId, String firstName, String lastName, String dateOfJoining, String emailAddress,
			String mobileNumber) {
		
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.dateOfJoining = dateOfJoining;
		this.emailAddress = emailAddress;
		this.mobileNumber = mobileNumber;
	}
	public Employee() {
		
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public String getDateOfJoining() {
		return dateOfJoining;
	}
	public String getEmailAddress() {
		return emailAddress;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public void setDateOfJoining(String dateOfJoining) {
		this.dateOfJoining = dateOfJoining;
	}
	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}
	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", dateOfJoining=" + dateOfJoining + ", emailAddress=" + emailAddress + ", mobileNumber="
				+ mobileNumber + "]";
	}
	
	
	
}
