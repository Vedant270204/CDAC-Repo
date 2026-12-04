import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateIntegers {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(20,60,40,20,80,60,20);
		
		Set<Integer> seen = new HashSet<Integer>();
		list.stream().filter(n->! seen.add(n)).distinct().collect(Collectors.toList()).forEach(System.out::println);
	}

}
