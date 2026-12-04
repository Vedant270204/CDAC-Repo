package app;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

import utility.Person;

public class StudentDeserializedDemo {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		ObjectInputStream ois=new ObjectInputStream(new FileInputStream("D:\\Know-it\\JAVA\\mystudent.txt"));
		Person [] p1=new Person[3];
		
		for(int i=0;i<p1.length;i++)
		{
			Object o=ois.readObject();
			if(o instanceof Person)
			{
				p1[i]=(Person)o;
			//	System.out.println(o);
				((Person) o).display();
			}
			
		}
		ois.close();

	}

}
