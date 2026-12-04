package cal;

public class SimpleCalculator implements i_Calculator {

	@Override
	public double add(int a, int b) {
		System.out.println("Addition : "+(a+b));
		return 0;
	}

	@Override
	public double subtract(int a, int b) {
		System.out.println("Substraction : "+(a-b));
		return 0;
	}

	@Override
	public double multiply(int a, int b) {
		System.out.println("Multiplication : "+(a*b));
		return 0;
	}

	@Override
	public double division(int a, int b) {
		System.out.println("Division : "+(a/b));
		return 0;
	}

}
