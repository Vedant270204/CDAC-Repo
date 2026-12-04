import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Que12 {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(85,12,64,55,91,36);
		list.stream().sorted();
		
		List<Integer> even = list.stream().filter(n->n%2==0).collect(Collectors.toList());
		
		System.out.println(even);

	}

}
