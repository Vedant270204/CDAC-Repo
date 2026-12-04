package demo;

public class Emp {
      private int empid;
      private String empname;
      private String dept;
      private float salary;
      private String city;
	  public Emp() {
		super();
		// TODO Auto-generated constructor stub
	  }
	  public Emp(int empid, String empname, String dept, float salary, String city) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.dept = dept;
		this.salary = salary;
		this.city = city;
	  }
	 
	  public String toString() {
		return "Emp [empid=" + empid + ", empname=" + empname + ", dept=" + dept + ", salary=" + salary + ", city="
				+ city + "]";
	  }
      
      
	
}
