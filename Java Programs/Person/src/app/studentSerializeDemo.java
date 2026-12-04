package app;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

import staff.Student;
import utility.Course;
import utility.Date;
import utility.Person;

public class studentSerializeDemo {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		Person p1[];
		p1=new Person[3];
		
		p1[0]=new Student("Athrava", new Date(15,2,2002), new Course(1001,"Java",120000), "AT250205", 25);
		p1[1]=new Student("Shahu", new Date(11,12,2003), new Course(1002, "CPP", 75000), "SH20004", 24);
		p1[2]=new Student("Mayur", new Date(12,12,2003), new Course(1003, "DBMS", 500000), "MY40502", 23);
         ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("D:\\Know-it\\JAVA\\mystudent.txt"));
         
         for(Person a:p1)
         {
        	 oos.writeObject(a);
        	 System.out.println("Data loaded succesfully");
         }
         oos.close();
         
         
	}

}
