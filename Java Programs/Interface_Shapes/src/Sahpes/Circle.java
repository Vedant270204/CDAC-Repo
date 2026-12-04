package Sahpes;

import interfacee.Drawable;

public class Circle implements Drawable {

	
	double radius;
	
	


	public Circle() {
		super();
		// TODO Auto-generated constructor stub
	}
	


	public Circle(double radius) {
		super();
		this.radius = radius;
	}


    @Override
	public void drawShape() {
		System.out.println("in to the shape circle");

	}

	@Override
	public double calculateArea() {
		
		return PI*radius*radius;
	}

}
