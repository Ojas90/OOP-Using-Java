
public class ParameterPassingMain {
	
	private static void changeAge(int ageCopy) {
		ageCopy = 35;
	}
	
	private static void changeBook(Book myBookCopy) {
		myBookCopy.setTitle("Black Water");
		myBookCopy.setPrice(985);
	}

	public static void main(String[] args) {
		int age = 25;
		System.out.println("Age before change: " + age);
		changeAge(age);
		System.out.println("Age after change: " + age);
		
		System.out.println("======================");
		
		Book myBook = new Book("Harry Potter", 1025);
		System.out.println("Book before change: ");
		System.out.println(myBook.getTitle());
		System.out.println(myBook.getPrice());
		changeBook(myBook);
		System.out.println("Book after change: ");
		System.out.println(myBook.getTitle());
		System.out.println(myBook.getPrice());

	}

}




