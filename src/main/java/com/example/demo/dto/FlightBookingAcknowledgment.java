package com.example.demo.dto;

public class FlightBookingAcknowledgment {

	private String status;
	private double totalAmount;
	private String prn;
	private long passengerId;
	
	
	public FlightBookingAcknowledgment() {
		super();
	}
	public FlightBookingAcknowledgment(String status, String prn, double totalAmount, long passengerId) {
		super();
		this.status = status;
		this.totalAmount = totalAmount;
		this.prn = prn;
		this.passengerId = passengerId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getPrn() {
		return prn;
	}
	public void setPrn(String prn) {
		this.prn = prn;
	}
	public long getPassengerId() {
		return passengerId;
	}
	public void setPassengerId(long passengerId) {
		this.passengerId = passengerId;
	}
	@Override
	public String toString() {
		return "FlightBookingAcknowledgment [status=" + status + ", totalAmount=" + totalAmount + ", prn=" + prn
				+ ", passengerId=" + passengerId + "]";
	}



}
