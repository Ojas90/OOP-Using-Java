package java_api_enhancements;

public class SwitchCaseExample {

	public static void main(String[] args) {
		int rating = 1;
		switch(rating) {
		case 1 -> System.out.println("Poor");
		case 2 -> System.out.println("Good");
		case 3 -> System.out.println("Excellent");
		default -> System.out.println("Invalid");
		}	
		System.out.println("====================");
		
		char status = 'A';
		String accountStatus = switch(status) {
		case 'O' -> "OPENED";
		case 'A' -> {
			String accStatus = "ACTIVE";
			yield accStatus;
		}
		case 'I' -> "INACTIVE";
		case 'C' -> "CLOSED";
		default -> "INVALID";
		};
		System.out.println(accountStatus);

	}

}









