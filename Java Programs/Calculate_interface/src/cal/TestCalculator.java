package cal;

public class TestCalculator {

	public static void main(String[] args) {
//		i_Calculator c1;
//		c1=new SimpleCalculator();
//		c1.add(5, 10);
//		c1.subtract(10, 5);
//		c1.multiply(5, 10);
//		c1.division(50, 5);
		
		
		iSciencetificCalculator s;
		s=new ScientificCalculator();
		System.out.println("Addition : "+s.add(50, 25));
		System.out.println("Substaction : "+s.subtract(100,30 ));
		System.out.println("Multiplication : "+s.multiply(25, 4));
		System.out.println("Division : "+s.division(100, 5));
		System.out.println("Cos : "+s.cos(90));
		System.out.println("Sin : "+s.sin(30));
		System.out.println("Tan : "+s.tan(60));

	}

}
