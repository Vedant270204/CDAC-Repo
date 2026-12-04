package demoo;

public class Calculator<T extends Number> {
	
	private T num1;
	private T num2;
	public Calculator() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Calculator(T num1, T num2) {
		super();
		this.num1 = num1;
		this.num2 = num2;
	}
	
	public Double add()
	{
		return num1.doubleValue()+num2.doubleValue();
	}

}
