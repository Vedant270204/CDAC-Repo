package ProducerConsumer;



public class Consumer implements Runnable {
	
	private Thread t;
	private Stock s;
	private boolean bRun;
	
	public Consumer(Stock s) {
		this.s = s;
		this.bRun = true;
		
		this.t = new Thread(this);
	}
	
	
	public void run() {
		while(bRun)
			s.consume();
	}
	

	public Thread getT() {
		return t;
	}

	public void setbRun(boolean bRun) {
		this.bRun = bRun;
	}
	
	

}
