package main;

import java.util.HashSet;
import java.util.Set;

import demoo.Student;

public class Studentmain {

	public static void main(String[] args) {
		
		Set<Student> st=new HashSet<>();
		
		st.add(new Student(101,"Vedant","Pune",95));
		st.add(new Student(102, "Mayur", "Pune", 85));
		st.add(new Student(103, "Shahu", "mumbai", 75));
		st.add(new Student(104, "Aatharva", "Kolhapur", 65));
		st.add(new Student(105, "Prathm", "mumbai", 55));
		st.add(new Student(106, "Eeshan", "Pune", 88));
		st.add(new Student(107, "Mangesh", "Kolhapur", 65));
		st.add(new Student(108, "Yash", "Pune", 45));
		st.add(new Student(109, "Rohan", "mumbai", 91));
		st.add(new Student(110, "Rupesh", "Nashik", 65));
		
		
		for(Student std:st)
		{
			System.out.println(std);
		}
		

	}

}
