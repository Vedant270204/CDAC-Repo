package staff;

import utility.Date;
import utility.I_travaler;

public class Programmer extends Employee implements I_travaler{
            private String projectTitle;
            private int extraHours;
            private double chargesPerExtrahrs;
            private int daysTravelled;
            private int travelingHrs;
        	private String passportDetails;
			public Programmer() {
				super();
				// TODO Auto-generated constructor stub
			}
			
			

			public Programmer(String name, Date bdate, int empId, double basicSalary, String projectTitle,
					int extraHours, double chargesPerExtrahrs, int daysTravelled, int travelingHrs,
					String passportDetails) {
				super(name, bdate, empId, basicSalary);
				this.projectTitle = projectTitle;
				this.extraHours = extraHours;
				this.chargesPerExtrahrs = chargesPerExtrahrs;
				this.daysTravelled = daysTravelled;
				this.travelingHrs = travelingHrs;
				this.passportDetails = passportDetails;
			}



			@Override
			public void display() {
				// TODO Auto-generated method stub
				super.display();
				System.out.println("Project Title : "+projectTitle);
				System.out.println("Extra hrs Worked : "+extraHours);
				System.out.println("Charges per hr : "+chargesPerExtrahrs)
				
				;
			}
			@Override
			public String toString() {
				// TODO Auto-generated method stub
				return super.toString()+"\nProject Title : "+projectTitle+"\nExtra Hours Worked : "+extraHours+"\nCharges Per Hrs : "+chargesPerExtrahrs;
			}
			@Override
			public double calSalary() {
				// TODO Auto-generated method stub
				return basicSalary+(extraHours*chargesPerExtrahrs)+calculateTA();
			}
            
            public String getProjectName()
            {
            	return projectTitle;
            }
			@Override
			public double calculateTA() {
				double dainRs = basicSalary * travellTA / 100;
				return daysTravelled * dainRs;

				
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
