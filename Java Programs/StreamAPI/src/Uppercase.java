import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Uppercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		Stream<String> str = Stream.of("Mayur","Vedant","Shahu","Aatharva","Yash");
		
		str.map(s->s.toUpperCase()).forEach(System.out::println);
	}

}
