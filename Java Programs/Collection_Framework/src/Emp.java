import java.util.Comparator;

public class Emp implements Comparator<Emp> {
     private int empid;
     private String name;
     float salary;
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




	
	 public int compareTo(Emp o) {
		int diff=0;
		diff=Float.compare(this.salary, o.salary);
		
		
	return diff;
	 }




	 @Override
	 public int compare(Emp o1, Emp o2) {
		// TODO Auto-generated method stub
		return 0;
	 }




	
     
     
}
