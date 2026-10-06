package com.rays.oop.polymorphism;

public class TestHomeLoan {

	public static void main(String[] args) {

		ICICIBank b1 = new ICICIBank();

		System.out.println(b1.bankName());
		System.out.println(b1.interestRate());

		System.out.println("------------");

		HDFCBank b2 = new HDFCBank();

		System.out.println(b2.bankName());
		System.out.println(b2.interestRate());

		System.out.println("------------");

		AxisBank b3 = new AxisBank();

		System.out.println(b3.bankName());
		System.out.println(b3.interestRate());

	}

}
