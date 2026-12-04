package Demos;

public class PrimeNum implements Runnable {
	
	private Thread t;
	private int first;
	private int last;
	
	 public Thread getT()
     {
     	return t;
     }

	public PrimeNum(int first, int last) {
		super();
		this.first = first;
		this.last = last;
		this.t=new Thread(this);
	}
	
	public void run()
	{
		boolean isPrime=true;
		for(int i=2;i<=last;i++)
		{
			isPrime=true;
			for(int j=2;j<i;j++)
			{
				if(i%j==0)
				{
					isPrime=false;
				}
				try {
					Thread.sleep(0);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}
			if(isPrime)
				System.out.println(i);
		}
		
	}

	
	

	
}
