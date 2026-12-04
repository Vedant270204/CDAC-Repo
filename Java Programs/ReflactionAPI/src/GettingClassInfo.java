import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class GettingClassInfo {

	public static void main(String[] args) throws ClassNotFoundException {

		try {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter the Fully Qualified Name of the class : ");
		
			String cname = br.readLine();
			
			Class c1 = Class.forName(cname);
			String s1 = new String("vedantpatil");

			Class c2 = s1.getClass();

			Class c3 = String.class;

			System.out.println("Package : " + c1.getPackageName());

			Class Superclass = c1.getSuperclass();
			System.out.println("Superclass : " + Superclass);
			
			Class [] ifaces = c1.getInterfaces();
			System.out.println(".........Implemented interface.....");
			for(Class f : ifaces) {
				System.out.println(f);
			}

			System.out.println(".....Constructors......");
			Constructor [] con = c1.getConstructors();
			for(Constructor allcon : con)
			{
				System.out.println(allcon);
			}
					
			System.out.println("......Methods.....");
			Method [] allmethods = c1.getMethods();
			for(Method m : allmethods)
			{
				System.out.println(m);
			}
			int n = c1.getModifiers();
			if(Modifier.isAbstract(n))
				System.out.println("Class is abstract");
			else
				System.out.println("Class is not abstract");
			
			if(Modifier.isFinal(n))
				System.out.println("Class is final");
			
			if(Modifier.isPublic(n))
				System.out.println("Class is public");
		} catch (IOException e) {
			System.out.println("Invalid Name");
			e.printStackTrace();
		}
	}

}
