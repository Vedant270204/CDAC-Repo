package app;

import staff.Administrator;
import staff.Employee;
import staff.Programmer;
import staff.SalesManager;
import utility.Date;

public class TestPerson {

	public static void main(String[] args) {

		Employee allemp[];
		allemp = new Employee[3];

//		allemp[0] = new SalesManager("Shahu", new Date(11, 5, 2002), 1001, 50000, 100000, 550);
//		allemp[1] = new Programmer("Mayur", new Date(1, 8, 2002), 1002, 80000, "Java Spring", 2, 500);
//		allemp[2] = new Administrator("Vedant", new Date(1, 1, 2004), 1003, 70000, 5000);

		for (int i = 0; i < allemp.length; i++) {
			System.out.println("*****************************");
			System.out.println("******************************");
			allemp[i].display();
			System.out.println("*****************************");

			System.out.println(allemp[i]);
			System.out.println("*****************************");
			System.out.println("******************************");
		}
		int sum=0;
		 for(int i=0;i<allemp.length;i++)
		 {
			 sum+=allemp[i].calSalary();
			 System.out.println("Salary: "+allemp[i].calSalary());
		 }
		 System.out.println("Total Salary : "+sum);
		

	}

}
