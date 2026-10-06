package com.rays.oop.encapsulation;

public class Account {

	private String number;
	private String accountType;
	private double balance;

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void deposite(double amount) {
		balance = balance + amount;
	}

	public void withdraw(double amount) {
		if (amount > balance) {
			System.out.println("insufficent fund transfer");
		} else {
			balance = balance - amount;
		}
	}

}
