package com.example.demo.Exception;

public class InsufficientAmount extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public InsufficientAmount(String msg) {
		super(msg);
	}
	
	

}
