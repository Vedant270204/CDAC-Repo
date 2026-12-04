package library;

public class PaperBook extends Book {

	private int NumberOfPages;
	Date DateOfPublished;

	public PaperBook() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PaperBook(int bookid, String book_title, float price, int numberOfPages, Date dateOfPublished) {
		super(bookid, book_title, price);
		NumberOfPages = numberOfPages;
		DateOfPublished = dateOfPublished;
	}

	public void display() {
		super.display();
		System.out.println("Number Of Pages : " + NumberOfPages);
		System.out.println("Date of Published : " + DateOfPublished);

	}

	@Override
	public float calculateCost() {
		System.out.println("Price in Paperbook: " + price);
		float total = 0;
		if (price <= 500) {
			total = ((price * 7) / 100);
		} else if (price > 500 && price <= 1000) {
			total = ((price * 5) / 100);
		} else if (price > 1000 && price <= 5000) {
			//System.out.println("Total in ebook: " + (price - (price * 7) / 100));
			total = (price * 2) / 100;
		}

		return price- total;
	}

}
