import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SumOfElements {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(50,20,40,25,45);
		Optional<Integer> sum = list.stream().reduce((a,b)->a+b);
		if(sum.isPresent())
		System.out.println("Sum of elements : "+sum.get());

	}

}
