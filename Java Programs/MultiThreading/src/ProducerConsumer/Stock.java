package ProducerConsumer;



//shared resource - locked 
public class Stock {
	private int qtyProduced;
	private int qtyConsumed;
	private volatile boolean bProduced;
	
	public Stock() {
		//qtyProduced = qtyConsumed = 0;
		//bProduced = false;
	}
	
	//used by producer thread
	/*public void produce() {	
		//wait till bProduced is true 
		while(bProduced)
			 ;
		qtyProduced++;
		System.out.println("Produced : "+qtyProduced);	
		bProduced = true;
	}*/
	
	public synchronized void produce() {
		if(bProduced) {
			try {
				this.wait();     //don't iterate, immediately CPU time
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		qtyProduced++;
		System.out.println("Produced : "+qtyProduced);	
		bProduced = true;
		notify();      //to consumer - producer ended is task
	}
	
	//used by consumer thread
	/*public void consume() {
		//wait till bProduced is false 
		while(!bProduced)
			;
		qtyConsumed++;
		System.out.println("Consumed : "+qtyConsumed);
		bProduced = false;
	}*/
	public synchronized void  consume() {
		if(!bProduced) {
			try {
				this.wait();     //don't iterate, immediately CPU time
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		qtyConsumed++;
		System.out.println("Consumed : "+qtyConsumed);	
		bProduced = false;
		notify();      //to producer - consumer ended is task
	}
	

	public int getQtyProduced() {
		return qtyProduced;
	}

	public int getQtyConsumed() {
		return qtyConsumed;
	}
	
	
	

}
