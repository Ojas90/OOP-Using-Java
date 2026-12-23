
public class BookMain {
	static {
		System.out.println("BookMain class is getting loaded...");
	}

	public static void main(String[] args) {	
		System.out.println("BookMain execution begins...");
		Book b1 = new Book();
		Book b2 = new Book("Sunny Days", 575);
		Book b3 = new Book(480, "Final Destination");
		System.out.println("Current no. of books: "+ Book.getTotalNumberOfBooks());
		Book b4 = new Book();
		Book b5 = new Book();
		System.out.println("Current no. of books: "+ Book.bookCount);
		for(int a=1;a<=10;a++)
			new Book();
		System.out.println("Current no. of books: "+ Book.bookCount);
		
		Book b2Copy = b2;
		b2Copy.setPrice(1000);
		System.out.println(b2.getPrice());
		b2 = new Book();
		System.out.println(b2.getPrice());
		
		
	}

}
