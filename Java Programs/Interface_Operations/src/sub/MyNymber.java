package sub;

import interfacee.AdvIntOperations;
import interfacee.BasicIntOperations;

public class MyNymber implements AdvIntOperations, BasicIntOperations {

	int num;
	
	public MyNymber() {
		super();
		// TODO Auto-generated constructor stub
	}


	public MyNymber(int num) {
		super();
		this.num = num;
	}


	public boolean isOdd(int num) {
			
		
		return num%2!=0;
	}

	
	public boolean isEven(int num) {
		// TODO Auto-generated method stub
		return num%2==0;
	}

	
	public boolean isPrime(int num) {
		if(num<2)
			return false;
		for(int i=2;i<num;i++)
		{
			if(num%i==0)
				return false;
		}
		return true;
	}


	public double calFactorial(int num) {
		double fact=1;
		for(int i=1;i<=num;i++)
		{
			fact=fact*i;
		}
		return fact;
	}

}
