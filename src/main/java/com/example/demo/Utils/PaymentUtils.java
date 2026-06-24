package com.example.demo.Utils;

import java.util.HashMap;
import java.util.Map;

import com.example.demo.Exception.InsufficientAmount;

public class PaymentUtils {
	
	private static Map<String, Double> paymentMap = new HashMap<>();
	{
		paymentMap.put("acc1", 5000.0);
		paymentMap.put("acc2", 12000.0);
		paymentMap.put("acc3", 10000.0);
		paymentMap.put("acc4", 9000.0);
		paymentMap.put("acc5", 20000.0);
	}
	
	public static boolean ValidateAvailableBalance(String accountNo, double totalAmount) {
		if(totalAmount > 10000) {
			throw new InsufficientAmount("Payment amount is too low.!");
		}
		else {
			return true;
		}

	}

}
