package library;

public class eBook extends Book

{
	private String downloadUrl;
	private double sizeinMBs;

	public eBook() {
		super();
	}

	public eBook(int bookid, String book_title, float price, String downloadUrl, double sizeinMBs) {
		super(bookid, book_title, price);
		this.downloadUrl = downloadUrl;
		this.sizeinMBs = sizeinMBs;
	}

	public void display() {
		super.display();
		System.out.println("Url :" + downloadUrl);
		System.out.println("Size :" + sizeinMBs);
	}

	@Override
	public float calculateCost() {
		// TODO Auto-generated method stub
		System.out.println("Price in ebook: " + price);
		float total = 0;
		if (price <= 500) {
			total = ((price * 2) / 100);
		} else if (price > 500 && price <= 1000) {
			total = ((price * 5) / 100);
		} else if (price > 1000 && price <= 5000) {
			//System.out.println("Total in ebook: " + (price - (price * 7) / 100));
			total = (price * 7) / 100;
		}

		return price- total;
	}

}
