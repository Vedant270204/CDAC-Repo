import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LongestString {

	public static void main(String[] args) {
		List<String> str=Arrays.asList("vedant","bhuvanesh","prathamesh","mayur");
	     Optional<String> s =str.stream().max(Comparator.comparingInt(String::length));
	     System.out.println(s);
		

	}

}
