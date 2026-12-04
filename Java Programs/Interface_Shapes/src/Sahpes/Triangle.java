package Sahpes;

import interfacee.Drawable;

public class Triangle implements Drawable {
	double height,length;
	
	

	public Triangle() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public Triangle(double height, double length) {
		super();
		this.height = height;
		this.length = length;
	}


	@Override
	public void drawShape() {
		System.out.println("into the traingle shape");

	}

	@Override
	public double calculateArea() {
		// TODO Auto-generated method stub
		return 0.5*length*height;
	}

}
