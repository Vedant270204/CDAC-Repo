package Apps;

import java.awt.PrintJob;
import java.awt.print.PrinterJob;

import Demos.Printer;
import Demos.PrintingJob;

public class PrinterMain {

	public static void main(String[] args) {
		
		Printer p = new Printer();
		
		PrintingJob p1 = new PrintingJob(p, "[", "Vedant Patil", "]");
		PrintingJob p2 = new PrintingJob(p, "{", "Mayur Bhosale", "}");
		PrintingJob p3 = new PrintingJob(p, "(", "Shahu Savant", ")");
		
		p1.getT().start();
		p2.getT().start();
		p3.getT().start();
		
		
		try {
		p1.getT().join();
		p2.getT().join();
		p3.getT().join();
		
		
		}catch(InterruptedException e)
		
		{
			e.printStackTrace();
		}
	}

}
