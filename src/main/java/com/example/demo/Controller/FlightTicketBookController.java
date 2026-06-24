package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.FlightBookingService;
import com.example.demo.dto.FlightBookingAcknowledgment;
import com.example.demo.dto.FlightBookingRequest;

@RestController
@RequestMapping("/booking")
public class FlightTicketBookController {
	 @Autowired
	    private FlightBookingService bookingService;

	    @PostMapping("/flight")
	    public FlightBookingAcknowledgment bookFlight(@RequestBody FlightBookingRequest request){
	        return bookingService.flightTicketBooking(request);
	    }
}
