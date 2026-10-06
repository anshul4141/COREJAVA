package com.rays.oop.abstraction;

public class TestBusinessman {

	public static void main(String[] args) {

		Richman r = new Businessman();
		r.earnMoney();
		r.donation();
		r.party();

		System.out.println("-----------");

		SocialWorker s = new Businessman();
		s.helpToOther();

	}

}
