package com.rays.oop.overriding;

public class Circle extends Shape {

	private int r;

	public int getR() {
		return r;
	}

	public void setR(int r) {
		this.r = r;
	}

	@Override
	public void area() {
		System.out.println("area of circle: " + (3.14 * r * r));
	}

}
