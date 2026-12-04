package Sahpes;

import interfacee.Drawable;

public class Rectrangle implements Drawable {
	double length,breadth;
	
	

	public Rectrangle() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public Rectrangle(double length, double breadth) {
		super();
		this.length = length;
		this.breadth = breadth;
	}


	@Override
	public void drawShape() {
	 System.out.println("in the rectrangle shape");

	}

	@Override
	public double calculateArea() {
		// TODO Auto-generated method stub
		return length*breadth;
	}

}
