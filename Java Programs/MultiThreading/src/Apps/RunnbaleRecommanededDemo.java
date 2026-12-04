package Apps;

import Demos.RunnableRecommended;

public class RunnbaleRecommanededDemo {

	public static void main(String[] args) {

		RunnableRecommended r = new RunnableRecommended();
		r.getT().start();

		for (int i = 1; i <= 5; i++) {
			System.out.println("Main Thread : " + i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			
		}
	}

	}

}
