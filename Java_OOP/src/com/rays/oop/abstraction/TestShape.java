package com.rays.oop.abstraction;

public class TestShape {

	public static void main(String[] args) {

		System.out.println("----------------");

		Shape s1 = new Circle();

		Circle c = (Circle) s1;
		c.setR(2);
		System.out.println(c.getR());
		c.area();

		System.out.println("-----------------");
		
		

	}

}
