package staff;

import utility.Date;
import utility.Person;

public abstract class Employee extends Person {
	
	public int empId;
	protected double basicSalary;
	
	
	public Employee()
	{
		super();
	}


	public Employee(String name, Date bdate, int empId, double basicSalary) {
		super(name, bdate);
		this.empId = empId;
		this.basicSalary = basicSalary;
	}
	public void display()
	{
		super.display();
		System.out.println("Employee Id : "+empId);
		System.out.println("Employee Salary : "+basicSalary);
		
	}


	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString()+"\nEMP ID : "+empId+"\nEMP Salary : "+basicSalary;
	}
	public abstract double calSalary();


	public double getBasicSalary() {
		return basicSalary;
	}


	public void setBasicSalary(double basicSalary) {
		this.basicSalary = basicSalary;
	}
	

}
