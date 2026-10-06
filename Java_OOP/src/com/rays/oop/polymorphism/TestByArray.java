package com.rays.oop.polymorphism;

public class TestByArray {

	public static void main(String[] args) {

		Bank[] banks = new Bank[3];

		banks[0] = new ICICIBank();
		banks[1] = new HDFCBank();
		banks[2] = new AxisBank();

		for (Bank bank : banks) {
			System.out.println(bank.bankName());
			System.out.println(bank.interestRate());
			System.out.println("----------------");
		}

	}

}
