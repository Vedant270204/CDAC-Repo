import java.util.Arrays;
import java.util.List;

public class SortedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(72,33,33,88,2,15,95,77);
		list.stream().distinct().sorted().forEach(System.out::println);
	}

}
