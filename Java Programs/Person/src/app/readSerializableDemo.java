package app;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

import staff.Employee;

public class readSerializableDemo {

	public static void main(String[] args) throws ClassNotFoundException, IOException {
		
		ObjectInputStream ois=(new ObjectInputStream(new FileInputStream("D:\\Know-it\\JAVA\\myempdata.txt")));
		Employee[] arr=new Employee[3];
	      
		for(int i=0;i<arr.length;i++)
		{
			Object obj= ois.readObject();
			if(obj instanceof Employee)
			{
				arr[i]=(Employee)obj;
				//System.out.println(obj);
				((Employee) obj).display();
			}
			   
		}
		ois.close();
	}
     
}
