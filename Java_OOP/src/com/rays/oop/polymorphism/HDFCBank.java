package com.rays.oop.polymorphism;

public class HDFCBank extends Bank {

	@Override
	public String bankName() {
		return "HDFCBnak";
	}

	@Override
	public double interestRate() {
		return 10.11;
	}

}
