package main;

public class Emp implements Comparable<Emp> {
     private int empid;
     private String name;
     private float salary;
	private int deptid;
     
     public Emp() {
		super();
		// TODO Auto-generated constructor stub
	 }


	 

	 public Emp(int empid, String name, float salary, int deptid) {
		super();
		this.empid = empid;
		this.name = name;
		this.salary = salary;
		this.deptid = deptid;
	}




	

	 @Override
	public String toString() {
		return "Emp [empid=" + empid + ", name=" + name + ", salary=" + salary + ", deptid=" + deptid + "]";
	}




	 public int getEmpid() {
		 return empid;
	 }




	 public void setEmpid(int empid) {
		 this.empid = empid;
	 }




	 public String getName() {
		 return name;
	 }




	 public void setName(String name) {
		 this.name = name;
	 }




	 public float getSalary() {
		 return salary;
	 }




	 public void setSalary(float salary) {
		 this.salary = salary;
	 }




	 public int getDeptid() {
		 return deptid;
	 }




	 public void setDeptid(int deptid) {
		 this.deptid = deptid;
	 }




	 @Override
	 public int compareTo(Emp o) {
		// TODO Auto-generated method stub
		return 0;
	 }




	 




//	 @Override
//	 public int compareTo(Emp o) {
//		int diff=0;
//		diff=Integer.compare(o.deptid, this.deptid);
//		if(diff==0)
//		{
//			diff=Float.compare(o.salary, this.salary);
//			if(diff==0)
//			{
//				diff=this.name.compareTo(o.name);
//				if(diff==0)
//				{
//					diff=Integer.compare(this.empid, o.empid);
//				}
//			}
//		}
//		
//		
//	return diff;
//	 }
//     
     
}
