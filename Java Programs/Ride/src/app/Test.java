package app;

import sub.BikeRide;
import sub.CarRide;
import superr.Ride;

public class Test {

	public static void main(String[] args) {

//		Ride r1=new BikeRide(123,"Mayur","MH20 AE 1572",true);
//		r1.display();
//		
//		Ride r2=new CarRide(101,"Vedant","MH02 AA 1288",4,false);
//		r2.display();
//		
		Ride r1[];
		r1=new Ride[4];
		
		
		r1[0]=new BikeRide(101,"Vedant", "MH20 AP 1234",true);
		r1[1]=new BikeRide(102, "Mayur", "MH12 MB 5623", false);
		r1[2]=new CarRide(103, "Shahu", "MH04 KK 8956", 5, true);
		r1[3]=new CarRide(104, "Aashish", "MH19 JK 4656", 4, false);
		
		
		
		for(int i=0;i<r1.length;i++)
		{
			r1[i].display();
			System.out.println("Ride Fare is : "+r1[i].calFare(20));
			System.out.println("-------------------------------------------------");
		}
		
		
	}

}
