import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondHighestNum {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(56,47,89,99,105,55,42);
		list.stream()
		.sorted(Comparator.reverseOrder())
		.skip(1)
		.limit(1)
		.forEach(System.out::println);

	}

}
