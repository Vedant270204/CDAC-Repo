package SyncFileReading;

public class DisplayFileApp {

	public static void main(String[] args) {
		DisplayFile d1 = new DisplayFile("D:\\Know-it\\JAVA\\TextFiles\\Box.java");
		DisplayFile d2 = new DisplayFile("D:\\Know-it\\JAVA\\TextFiles\\Calculator.java");
		DisplayFile d3 = new DisplayFile("D:\\Know-it\\JAVA\\TextFiles\\DigitSum.java");
		
		
		
		d1.getT().start();
		d2.getT().start();
		d3.getT().start();
		
		
		
		try {
			d1.getT().join();
			d2.getT().join();
			d3.getT().join();
		} catch (InterruptedException e) {
		
			e.printStackTrace();
		}
		
		
		System.out.println("File Read Succesfully..... ");
		
		

	}

}
