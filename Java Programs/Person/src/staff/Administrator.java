package staff;

import utility.Date;

public class Administrator extends Employee {

	private double allowance;

	public Administrator(String name, Date bdate, int empId, double basicSalary, double allowance) {
		// TODO Auto-generated constructor stub
		super(name, bdate, empId, basicSalary);
		this.allowance = allowance;
	}



	@Override
	public void display() {
		// TODO Auto-generated method stub
		super.display();
		System.out.println("Allowance : "+allowance);
		
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString()+"\nAllowance : "+allowance;
	}



	@Override
	public double calSalary() {
		// TODO Auto-generated method stub
		return basicSalary+allowance;
	}
	public double getAllowance()
	{
		return allowance;
	}
	
	
}
