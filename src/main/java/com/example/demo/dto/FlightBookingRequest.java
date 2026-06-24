package com.example.demo.dto;

import com.example.demo.Entity.PassengerInfo;
import com.example.demo.Entity.PaymentInfo;
import lombok.Data;

@Data
public class FlightBookingRequest {
	private PassengerInfo passengerInfo;
	private PaymentInfo paymentInfo;
	
	
	
	public PassengerInfo getPassengerInfo() {
		return passengerInfo;
	}



	public void setPassengerInfo(PassengerInfo passengerInfo) {
		this.passengerInfo = passengerInfo;
	}



	public PaymentInfo getPaymentInfo() {
		return paymentInfo;
	}



	public void setPaymentInfo(PaymentInfo paymentInfo) {
		this.paymentInfo = paymentInfo;
	}



	public FlightBookingRequest(PassengerInfo passengerInfo, PaymentInfo paymentInfo) {
		super();
		this.passengerInfo = passengerInfo;
		this.paymentInfo = paymentInfo;
	}



	@Override
	public String toString() {
		return "FlightBookingRequest [passengerInfo=" + passengerInfo + ", paymentInfo=" + paymentInfo + "]";
	}
	
	
	

}
