package staff;

import utility.Course;
import utility.Date;
import utility.Person;

public class Student extends Person {

	private Course course;
	private String PRN;
	 transient int age;
	
	 


	 public Student() {
		super();
		// TODO Auto-generated constructor stub
	}


	


	 public Student(String name, Date bdate, Course course, String pRN, int age) {
		super(name, bdate);
		this.course = course;
		PRN = pRN;
		this.age = age;
	}


	 public Course getCourse() {
		 return course;
	 }

	 public void setCourse(Course course) {
		 this.course = course;
	 }

	 public String getPRN() {
		 return PRN;
	 }

	 public void setPRN(String pRN) {
		 PRN = pRN;
	 }

	 public int getAge() {
		 return age;
	 }

	 public void setAge(int age) {
		 this.age = age;
	 }





	 @Override
	 public void display() {
		// TODO Auto-generated method stub
		super.display();
		course.display();
		System.out.println("\n PRN : "+PRN);
    	System.out.println("\n Age : "+age);
	 }
	 
   
}
