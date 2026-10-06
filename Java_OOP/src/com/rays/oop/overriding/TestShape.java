package com.rays.oop.overriding;

public class TestShape {

	public static void main(String[] args) {

		Circle c = new Circle();

		c.setR(5);

		System.out.println(c.getR());
		c.area();
		
		System.out.println("--------------");
		
		Rectangle r = new Rectangle();
		
		r.setLenght(4);
		r.setWidth(2);
		
		System.out.println(r.getLenght());
		System.out.println(r.getWidth());
		r.area();

	}

}
