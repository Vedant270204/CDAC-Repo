package SycnWriteFile;

public class WriteApp {

	public static void main(String[] args)  {
		
		DisplayWrite dw1 = new DisplayWrite("D:\\Know-it\\JAVA\\TextFiles\\writedata.txt", 50);
		DisplayWrite dw2 = new DisplayWrite("D:\\Know-it\\JAVA\\TextFiles\\writedata.txt", 10);
		DisplayWrite dw3 = new DisplayWrite("D:\\Know-it\\JAVA\\TextFiles\\writedata.txt", 25);
		
		dw1.getT().start();
		dw2.getT().start();
		dw3.getT().start();
		
		
		
		
		try {
			dw1.getT().join();
			dw2.getT().join();
			dw3.getT().join();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		

	}

}
