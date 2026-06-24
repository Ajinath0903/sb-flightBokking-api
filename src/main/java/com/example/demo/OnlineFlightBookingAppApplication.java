package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class OnlineFlightBookingAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineFlightBookingAppApplication.class, args);
		System.out.println("Flight Booking Service Working..!");
	}

}
