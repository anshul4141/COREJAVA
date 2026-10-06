package com.rays.oop.constructor;

public class TestAccount {

	public static void main(String[] args) {

		// if you use default constructor you need setter method to set attributes value
		Account a1 = new Account();
//		a1.setAccNumber("");
//		a1.setAccType("");
//		a1.setBalance(0.0);

		// if you use parameterize constructor you don't need setter method to set attributes value
		// attributes value set in constructor parameter at the time of instance creation
		Account a2 = new Account("547875457", "saving", 800.0);

		System.out.println(a2.getAccNumber());
		System.out.println(a2.getAccType());
		System.out.println(a2.getBalance());

	}

}
