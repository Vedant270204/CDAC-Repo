package superr;

public abstract class Ride {

	private int rideid;
	private String custName;
	
	
	public Ride() {
		super();
	}

	public Ride(int rideid, String custName) {
		super();
		this.rideid = rideid;
		this.custName = custName;
	}
	
	public void display()
	{
		System.out.println("Ride ID : "+rideid);
		System.out.println("Name of customer : " +custName);
	}
	public abstract float calFare(float distance);
}
