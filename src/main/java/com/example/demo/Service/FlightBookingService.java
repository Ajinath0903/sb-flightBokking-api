package com.example.demo.Service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.PassengerInfo;
import com.example.demo.Entity.PaymentInfo;
import com.example.demo.Repository.PassengerInfoRepository;
import com.example.demo.Repository.PaymentInfoRepository;
import com.example.demo.Utils.PaymentUtils;
import com.example.demo.dto.FlightBookingAcknowledgment;
import com.example.demo.dto.FlightBookingRequest;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class FlightBookingService {
	@Autowired
	private PassengerInfoRepository passengerInfoRepository;

	@Autowired
	private PaymentInfoRepository paymentIntoRepository;

	public FlightBookingAcknowledgment flightTicketBooking(FlightBookingRequest request){
		PassengerInfo  passengerInfos= request.getPassengerInfo();
		passengerInfos = passengerInfoRepository.save(passengerInfos);

		PaymentInfo paymentInfo = request.getPaymentInfo();

		PaymentUtils.ValidateAvailableBalance
		(paymentInfo.getAccountNo(),
				passengerInfos.getAmount());

		paymentInfo.setPassengerId(passengerInfos.getpId());
		paymentInfo.setTotalAmount(passengerInfos.getAmount());
		paymentIntoRepository.save(paymentInfo);

		return new FlightBookingAcknowledgment("SUCCESS",
				UUID.randomUUID().toString().split("-")[0],
				passengerInfos.getAmount(), passengerInfos.getpId());

	}

}
