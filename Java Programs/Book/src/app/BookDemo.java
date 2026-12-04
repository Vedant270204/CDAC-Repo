package app;

import library.*;

//import library.Date;
//import library.PaperBook;
//import library.eBook;

public class BookDemo {

	public static void main(String[] args) {

//		PaperBook b1 = new PaperBook(101, "Fire", 150.0f, 110, new Date(12, 10, 2003));
//		b1.display();
//		eBook b2 = new eBook(102,"ICE",505.5f,"ice@ice",50);
//		b2.display();

		Book[] b1;
		b1 = new Book[5];

		b1[0] = new eBook(1001, "Abc", 1500f, "abc@abc", 45);
		b1[1] = new eBook(1002, "Xyz", 560.5f, "xyz@xyz", 20);
		b1[2] = new eBook(1003, "Pqr", 780.5f, "pqr@pqr", 40);
		b1[3] = new PaperBook(1004, "Fire", 1500.0f, 110, new Date(12, 10, 2003));
		b1[4] = new PaperBook(1005, "ice", 1050.0f, 160, new Date(11, 12, 2004));

		for (int i = 0; i < b1.length; i++) {
			b1[i].display();
			System.out.println("Book Cost after Discount : " + b1[i].calculateCost());
			System.out.println("------------------------------------------");
		}

	}

}
