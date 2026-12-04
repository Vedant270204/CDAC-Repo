package subb;

import superr.Account;

public class RecurrentAcc extends Account {
	private double installment_Amt;
	private int noOfInstalment;
	static float interest_rate;
	
	static
	{
		interest_rate=7.5f;
	}

	public RecurrentAcc() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RecurrentAcc(int accno, String name, double balance, double installment_Amt, int noOfInstalment) {
		super(accno, name, balance);
		this.installment_Amt = installment_Amt;
		this.noOfInstalment = noOfInstalment;
	}

	@Override
	public double calBalance() {
		double interest=balance*installment_Amt/100;
		return balance+(installment_Amt*noOfInstalment)+interest;
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		super.display();
		System.out.println("Instalment Amt :: "+installment_Amt);
		System.out.println("No. Of Instalment :: "+noOfInstalment);
	}

	@Override
	public void withdraw(double amt) {
		System.out.println("Withdrawl not allowed in Recurrent Account !!");
		
	}
   
	
}
