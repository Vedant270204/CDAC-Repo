package Demos;

import javax.sql.rowset.spi.SyncResolver;

public class Printer {

	public void print(String header, String body, String footer) {
		synchronized(this) {     
		try {
			
			System.out.print(header);
			Thread.sleep(500);
			System.out.print(body);
			Thread.sleep(500);
			System.out.print(footer);
			Thread.sleep(500);

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
	} 

	
	
	public synchronized void syncMethodprint(String header, String body, String footer) {
	  
		try {
			
			System.out.print(header);
			Thread.sleep(500);
			System.out.print(body);
			Thread.sleep(500);
			System.out.print(footer);
			Thread.sleep(500);

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	
	} 

}
