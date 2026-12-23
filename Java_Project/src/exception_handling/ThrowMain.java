package exception_handling;

public class ThrowMain {
	private static int doDivide(int x, int y) {
		if(y == 0) {
			RuntimeException rx = 
			new RuntimeException("Unable to perform division");
			throw rx;
		}
		return x / y;
	}
	public static void main(String[] args) {
		try {
			System.out.println(doDivide(400, 80));
			System.out.println(doDivide(49, 0));
			System.out.println(doDivide(70, 14));
		}
		catch(RuntimeException rxRef) {
			String errorMessage = rxRef.getMessage();
			System.out.println(errorMessage);
		}
	
	}

}
