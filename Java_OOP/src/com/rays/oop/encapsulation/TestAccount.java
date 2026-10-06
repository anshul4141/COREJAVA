package com.rays.oop.encapsulation;

public class TestAccount {

	public static void main(String[] args) {

		Account a = new Account();

		a.setNumber("54548721254");
		a.setAccountType("saving");
		a.setBalance(500.25);

		System.out.println(a.getNumber());
		System.out.println(a.getAccountType());
		System.out.println(a.getBalance());
		a.deposite(250.26);
		System.out.println("balance after deposite: " + a.getBalance());
		a.withdraw(500);
		System.out.println("balance after withdraw: " + a.getBalance());

		System.out.println("-------------");

		Account a1 = new Account();

		a1.setNumber("548454819887");
		a1.setAccountType("current");
		a1.setBalance(4500.25);

		System.out.println(a1.getNumber());
		System.out.println(a1.getAccountType());
		System.out.println(a1.getBalance());

	}

}
