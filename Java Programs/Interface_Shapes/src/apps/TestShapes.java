package apps;

import Sahpes.Circle;
import Sahpes.Rectrangle;
import Sahpes.Triangle;
import interfacee.Drawable;

public class TestShapes {

	public static void main(String[] args) {
		
		Drawable [] d;
		d=new Drawable[3];
		
		d[0]= new Circle(10);
		d[1]=new Rectrangle(10,20);
		d[2]=new Triangle(10,20);
		
		for(int i=0;i<d.length;i++)
		{
			System.out.println(d[i].calculateArea());
			
		}
		
		

	}

}
