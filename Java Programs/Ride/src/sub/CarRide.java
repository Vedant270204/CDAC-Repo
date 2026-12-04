package sub;

import superr.Ride;

public class CarRide extends Ride {
	
	private String carNumber;
	private int SeatCapacity;
	private boolean acAvailable;
	 static int  chargesperKm;
	
	  static
		{
			chargesperKm=18;
		}
		
	public CarRide() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CarRide(int rideid, String custName, String carNumber, int seatCapacity, boolean acAvailable) {
		super(rideid, custName);
		this.carNumber = carNumber;
		SeatCapacity = seatCapacity;
		this.acAvailable = acAvailable;
	}
	
	public void display()
	{
		super.display();
		System.out.println("Car Number : "+ carNumber);
		System.out.println("Seat Capacity : " + SeatCapacity);
		System.out.println("Is Ac Available : " + acAvailable);
	}

	@Override
	public float calFare(float distance) {
             float basefare;
             if(acAvailable==true)
		 basefare=((3*distance)+distance*chargesperKm);
             else
            	 basefare=(distance*chargesperKm); 
		 return basefare;
	}
	

}
