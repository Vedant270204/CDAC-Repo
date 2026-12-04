package staff;

import utility.Date;
import utility.I_travaler;

public class SalesManager extends Employee implements I_travaler {
	private double salesTarget;
	private double perCommision;
	private double travalingDays;
	private int travelingHrs;
	private String passportDetails;
	
	public SalesManager() {
		super();
		// TODO Auto-generated constructor stub
	}

	



	public SalesManager(String name, Date bdate, int empId, double basicSalary, double salesTarget, double perCommision,
			double travalingDays, int travelingHrs, String passportDetails) {
		super(name, bdate, empId, basicSalary);
		this.salesTarget = salesTarget;
		this.perCommision = perCommision;
		this.travalingDays = travalingDays;
		this.travelingHrs = travelingHrs;
		this.passportDetails = passportDetails;
	}




	@Override
	public void display() {
		
		super.display();
		System.out.println("Sales Target : "+salesTarget);
		System.out.println("Commision : "+perCommision);
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString()+"\nSales Target = "+salesTarget+"\nCommision : "+perCommision;
	}

	@Override
	public double calSalary() {
		// TODO Auto-generated method stub
		return basicSalary+(salesTarget*(perCommision/100))+this.calculateTA();
		
	}
	public double GetTarget()
	{
		return salesTarget;
	}

	@Override
	public double calculateTA() {
		double daysinRs;
		daysinRs=basicSalary*travellTA/100;
		return travalingDays*daysinRs;
	}



	@Override
	public String getPassportDetails() {
		// TODO Auto-generated method stub
		return passportDetails;
	}



	@Override
	public int getTravelsHrs() {
		// TODO Auto-generated method stub
		return travelingHrs;
	}

	
	

}
