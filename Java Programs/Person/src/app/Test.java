package app;

import staff.Administrator;
import staff.Employee;
import staff.Programmer;
import staff.SalesManager;

import utility.Date;
import utility.I_travaler;

public class Test {
	public static void showmoredetail(Employee[] e) {

		for (int i = 0; i < e.length; i++) {
			System.out.println("--------------------------------");
			if (e[i] instanceof SalesManager) {
				System.out.println("SalesManager Target : " + ((SalesManager) e[i]).GetTarget());
			}
			if (e[i] instanceof Programmer) {
				System.out.println("Programmer Project Title : " + ((Programmer) e[i]).getProjectName());
			}
			if (e[i] instanceof Administrator) {
				System.out.println("Administrator Allowance :" + ((Administrator) e[i]).getAllowance());
			}
		}

	}

	public static void showTAinfo(Employee[] e) {
		
		System.out.println("*************TA**************");
		for (int i = 0; i < e.length; i++) {
			if (e[i] instanceof I_travaler) {
				System.out.println();
				System.out.print(e[i].empId + " : ");
				System.out.print(e[i].getBasicSalary() + " : ");
				System.out.println(((I_travaler) e[i]).calculateTA());

				System.out.println("***********************************");
				System.out.println("Passport Detail : "+((I_travaler)e[i]).getPassportDetails());
				System.out.println("Travel hrs :"+((I_travaler)e[i]).getTravelsHrs());
				
			
				

			}
		}
	}
	public static void total(Employee[] e)
	{
		int totalHrs=0;
		for (int i = 0; i < e.length; i++) {
			if (e[i] instanceof I_travaler) {
				
				totalHrs+=((I_travaler)e[i]).getTravelsHrs();
			}
		
		}
		System.out.println("Total Hrs Travelled by Employee : "+totalHrs);
			}
		
	

	
	public static void main(String[] args) {
		Employee[] e;
		e = new Employee[3];
		e[0] = new SalesManager("Vedant", new Date(12, 2, 2004), 101, 50000, 20000, 200, 50, 12, "correct");
		e[1] = new Programmer("Mayur", new Date(20, 1, 2002), 102, 80000, "Java", 5, 500, 10, 5, "Not correct");
		e[2] = new Administrator("Shahu", new Date(26, 4, 2002), 103, 40000, 5000);

		showmoredetail(e);
		showTAinfo(e);
		total(e);
		
		

	}

}
