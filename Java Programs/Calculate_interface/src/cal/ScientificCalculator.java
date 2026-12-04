package cal;

public class ScientificCalculator implements iSciencetificCalculator {

	@Override
	public double add(int a, int b) {
		// TODO Auto-generated method stub
		return a+b;
	}

	@Override
	public double subtract(int a, int b) {
		// TODO Auto-generated method stub
		return a-b;
	}

	@Override
	public double multiply(int a, int b) {
		// TODO Auto-generated method stub
		return a*b;
	}

	@Override
	public double division(int a, int b) {
		// TODO Auto-generated method stub
		return a/b;
	}

	@Override
	public double sin(double angle) {
		// TODO Auto-generated method stub
		return Math.sin(angle);
	}

	@Override
	public double cos(double angle) {
		// TODO Auto-generated method stub
		return Math.cos(angle);
	}

	@Override
	public double tan(double angle) {
		// TODO Auto-generated method stub
		return Math.tan(angle);
	}

}
