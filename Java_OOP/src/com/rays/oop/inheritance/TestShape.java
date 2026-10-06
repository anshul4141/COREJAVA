package com.rays.oop.inheritance;

public class TestShape {

	public static void main(String[] args) {

		System.out.println("----rectangle----");

		Rectangle r = new Rectangle();

		r.setColor("Red");
		r.setBorderWidth(1);
		r.setLength(5);
		r.setWidth(2);

		System.out.println(r.getColor());
		System.out.println(r.getBorderWidth());
		System.out.println(r.getLength());
		System.out.println(r.getWidth());
		r.area();

		System.out.println("----circle----");

		Circle c = new Circle();

		c.setColor("blue");
		c.setBorderWidth(1);
		c.setRadius(4);

		System.out.println(c.getColor());
		System.out.println(c.getBorderWidth());
		System.out.println(c.getRadius());
		c.area();

		System.out.println("----triangle----");
	}

}
