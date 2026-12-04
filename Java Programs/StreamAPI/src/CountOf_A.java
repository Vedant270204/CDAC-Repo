import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CountOf_A {

	public static void main(String[] args) {
		List<String> str = Arrays.asList("aatharva","aashish","vedant","mayur","ajay");
		int count =(int) (str.stream().filter(s->s.startsWith("a")).count());
		
		System.out.println("Count of 'a' is : "+count);
		
		
		
		

	}	

}
