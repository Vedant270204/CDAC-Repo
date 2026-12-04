package superr;

public abstract class Account {
	private int accno;
	private String name;
	protected double balance;
	
	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Account(int accno, String name, double balance) {
		super();
		this.accno = accno;
		this.name = name;
		this.balance = balance;
	}
	public double calBalance()
	{
		return balance;
	}
	public void display()
	{
		System.out.println("Account Number :: "+accno);
		System.out.println("Name Holder Name :: "+name);
		System.out.println("Balance :: "+balance);
	}
	public abstract void withdraw(double amt);
	
		
	

}
