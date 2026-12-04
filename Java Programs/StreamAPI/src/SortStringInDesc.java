import java.util.Comparator;
import java.util.Iterator;
import java.util.stream.Stream;

public class SortStringInDesc {

	public static void main(String[] args) {
		Stream<String> str = Stream.of("Mayur","Vedant","Shahu","Aashish");
		str.sorted(Comparator.reverseOrder()).forEach(System.out::println);

	}

}
