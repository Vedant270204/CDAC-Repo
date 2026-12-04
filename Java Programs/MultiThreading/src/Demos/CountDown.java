package Demos;

public class CountDown implements Runnable {
           private Thread t;
           private String Name;
           private int num;
           
        public Thread getT()
        {
        	return t;
        }
        
        
	
	
	
	
	public CountDown(String name, int num) {
			super();
			Name = name;
			this.num = num;
			this.t=new Thread(this);
		}


	public void run() {
		while(num>=0)
		{
			System.out.println(Name+" threads prints "+num);
			num--;
			
		}

	}

}
