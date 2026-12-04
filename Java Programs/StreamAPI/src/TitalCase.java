import java.util.stream.Stream;

public class TitalCase {

	public static void main(String[] args) {
		Stream<String> str = Stream.of("vedant","yash","eeshan","mayur");
		str.map(s->{
			StringBuilder sb=new StringBuilder(s);
			sb.replace(0, 1, Character.toString(s.charAt(0)).toUpperCase());
			return new String(sb);
		}).forEach(System.out::println);

	}

}
