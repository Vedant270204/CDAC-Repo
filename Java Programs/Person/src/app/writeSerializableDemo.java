package app;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

import staff.Administrator;
import staff.Employee;
import staff.Programmer;
import staff.SalesManager;
import utility.Date;

public class writeSerializableDemo {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		Employee[] arr;
		
		arr = new Employee[3];
		arr[0] = new SalesManager("Vedant", new Date(12, 2, 2004), 101, 50000, 20000, 200, 50, 12, "correct");
		arr[1] = new Programmer("Mayur", new Date(20, 1, 2002), 102, 80000, "Java", 5, 500, 10, 5, "Not correct");
		arr[2] = new Administrator("Shahu", new Date(26, 4, 2002), 103, 40000, 5000);
		
		
		ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("D:\\Know-it\\JAVA\\myempdata.txt"));
		
		for(Employee e: arr)
		{
			oos.writeObject(e);
			System.out.println("Data loaded succefully");
		}
		oos.close();


	}

}
