package Apps;

import Demos.CountDown;

public class CountDownMain {

	public static void main(String[] args) {

		CountDown cd1 = new CountDown("First : ", 150);
		CountDown cd2 = new CountDown("Second", 200);
		CountDown cd3 = new CountDown("Third", 115);

		cd1.getT().start();
		cd2.getT().start();
		cd3.getT().start();

		try {
			cd1.getT().join();
			cd2.getT().join();
			cd3.getT().join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("All threads are executed !!!");
	}

}
