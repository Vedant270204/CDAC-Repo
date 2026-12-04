package library;

public abstract class Book {

	private int bookid;
	private String book_title;
	protected float price;

	public Book() {
		bookid = 0;
		book_title = new String("");
		price = 0;

	}

	public Book(int bookid, String book_title, float price) {
		super();
		this.bookid = bookid;
		this.book_title = book_title;
		this.price = price;
	}

	public void display() {
		System.out.println(" BOOK ID : " + bookid);
		System.out.println("BOOK TITLE : " + book_title);
		System.out.println("BOOK PRICE : " + price);
	}

	public abstract float calculateCost();
}
