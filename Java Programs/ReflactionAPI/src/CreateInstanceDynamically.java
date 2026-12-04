import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class CreateInstanceDynamically {

	public static void main(String[] args) throws IOException, ClassNotFoundException, NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException, IllegalArgumentException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter fully qualified name of the class : ");
		String cname = br.readLine(); 
		
		Class c = Class.forName(cname);
		
		Constructor con = c.getConstructor(char[].class  , int.class, int.class);
		
		char [] chars = {'v','e','d','a','n','t'};
Object obj = con.newInstance(chars,2,4);
		
		String str = (String)obj;
		
		System.out.println(str);    
		
		System.out.println("Enter the method name : ");   
		
		String mname = br.readLine();
		
		Method m = c.getMethod(mname, String.class);
		
		System.out.println(m.invoke(obj, "come"));  
		
		

	}

}
