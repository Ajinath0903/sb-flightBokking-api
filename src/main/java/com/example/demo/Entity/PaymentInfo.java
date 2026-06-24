package com.example.demo.Entity;

import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Payment_Info")
public class PaymentInfo {
	@Id
	@GeneratedValue(generator = "uuid2")
	@GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
	private String paymentId;
	private String accountNo;
	private double totalAmount;
	private String cardType;
	private long passengerId;
	
	public PaymentInfo() {
		super();
	}

	public PaymentInfo(String paymentId, String accountNo, double totalAmount, String cardType, long passengerId) {
		super();
		this.paymentId = paymentId;
		this.accountNo = accountNo;
		this.totalAmount = totalAmount;
		this.cardType = cardType;
		this.passengerId = passengerId;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public long getPassengerId() {
		return passengerId;
	}

	public void setPassengerId(long passengerId) {
		this.passengerId = passengerId;
	}

	@Override
	public String toString() {
		return "PaymentInfo [paymentId=" + paymentId + ", accountNo=" + accountNo + ", amount=" + totalAmount + ", cardType="
				+ cardType + ", passengerId=" + passengerId + "]";
	}

	
}
