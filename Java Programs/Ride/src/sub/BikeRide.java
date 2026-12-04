package sub;

import superr.Ride;

public class BikeRide extends Ride {
	private String BikeNumber;
	private boolean HelmateProvided;
	
	 static int  chargesperKm;
		
	  static
		{
			chargesperKm=10;
		}
	public BikeRide() {
		super();
		// TODO Auto-generated constructor stub
	}
	public BikeRide(int rideid, String custName, String bikeNumber, boolean helmateProvided) {
		super(rideid, custName);
		BikeNumber = bikeNumber;
		HelmateProvided = helmateProvided;
	}
	public void display()
	{
		super.display();
		System.out.println("Bike Number  : "+ BikeNumber);
	    System.out.println("Is a Helmate Proviede : " +HelmateProvided);	
		
	}
	@Override
	public float calFare(float distance) {
		float basefare = 0 ;
		if(HelmateProvided==true)
	 basefare=(distance*chargesperKm)+50;
		else
			 basefare=(distance*chargesperKm);
		return basefare;
		
	}
	

}
