import java.util.Arrays;
import java.util.List;


public class EvenNo {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(12,55,78,24,20,15,77);
		
		list.stream()
		.filter(s->s%2==0)
		.forEach(System.out::println);
		
		

	}

}
