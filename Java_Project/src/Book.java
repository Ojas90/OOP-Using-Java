
public class Book {
	private String title;
	private int price;
	static int bookCount;
	private static int totalNumberOfBooks;
	
	static {
		int x = 10;
		int y = 90;
		int startWith = x + y;
		bookCount = startWith;
	}
	public static int getTotalNumberOfBooks(){
		return totalNumberOfBooks;
	}
	
	public Book() {
		title = "Roman Holiday";
		price = 375;
		bookCount++;
		totalNumberOfBooks++;
	}
	public Book(String title, int price) {
		super();
		this.title = title;
		this.price = price;
		bookCount++;
		totalNumberOfBooks++;
	}
	public Book(int price, String title) {
		super();
		this.price = price;
		this.title = title;
		bookCount++;
		totalNumberOfBooks++;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		//System.out.println(bookCount);
		this.title = title;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	

}
