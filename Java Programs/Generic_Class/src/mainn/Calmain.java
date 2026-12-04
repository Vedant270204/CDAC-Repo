package mainn;

import demoo.Calculator;

public class Calmain {

	public static void main(String[] args) {
		Calculator<Number> c1=new Calculator<Number>(40,50);
		System.out.println(c1.add());
		
		Calculator<Number> c2=new Calculator<Number>(4.5,3.5);
		System.out.println(c2.add());
		
		

	}

}
