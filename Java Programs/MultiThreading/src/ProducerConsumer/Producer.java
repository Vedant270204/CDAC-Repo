package ProducerConsumer;




public class Producer implements Runnable {

	
	private Thread t;
	private Stock s;
	private boolean bRun;  //false
	
	public Producer(Stock s) {
		this.s = s;
		this.bRun = true;
		
		this.t = new Thread(this);
	}
	
	

	public void run() {
		while(bRun)
			s.produce();
	}
	

	public Thread getT() {
		return t;
	}

	public void setbRun(boolean bRun) {
		this.bRun = bRun;
	}
	
	

}
