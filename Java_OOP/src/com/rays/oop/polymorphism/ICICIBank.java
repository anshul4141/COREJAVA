package com.rays.oop.polymorphism;

public class ICICIBank extends Bank {

	@Override
	public String bankName() {
		return "ICICBank";
	}

	@Override
	public double interestRate() {
		return 12.1;
	}

}
