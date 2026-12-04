package subb;

import superr.Account;

public class SavingAcc extends Account {
	
  
	static float  intrest_rate;
	
	static
	{
		intrest_rate=5.5f;
	}

	public SavingAcc() {
		super();
		// TODO Auto-generated constructor stub
	}


	public SavingAcc(int accno, String name, double balance) {
		super(accno, name, balance);
		
	}







	@Override
	public double calBalance() {
		double interest;
		interest = (balance * intrest_rate) / 100;

		return balance + interest;

		
	}

	

	@Override
	public void withdraw(double amt) {
		if(balance-amt>=1000)
		{
			balance=balance-amt;
			System.out.println("Withdrawal Succesful...");
		}
		else
		{
			System.out.println("Withdrawal  not allowed !! ");
		}

		
	}
	
}
