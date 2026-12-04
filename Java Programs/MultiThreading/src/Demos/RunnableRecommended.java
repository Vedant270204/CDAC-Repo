package Demos;

public class RunnableRecommended implements Runnable{
	
	private Thread t;
	
	
	public Thread getT() {
		return t;
	}

	public RunnableRecommended()
	{
		t=new Thread(this);
	}


	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			System.out.println("Child Thread : "+i);
			try {
				Thread.sleep(500);
				}catch (InterruptedException e) {
					e.printStackTrace();
				
		}
	}
	}

}
