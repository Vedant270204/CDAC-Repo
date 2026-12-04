import java.util.Arrays;
import java.util.List;

public class GreterthanFive {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2,3,5,8,2,15,77);
		list.stream().filter(n->n>5).limit(1).forEach(System.out::println);
		

	}

}
