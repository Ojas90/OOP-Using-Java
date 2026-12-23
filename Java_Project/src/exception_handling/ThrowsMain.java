package exception_handling;

public class ThrowsMain {
	private static void doTest() throws Exception {
		
	}
	private static void performTest() throws Exception {//CALLED Program
		
	}
	private static void callPerformTest() throws Exception{//CALLING Program
		performTest();
	}
	private static void callDoTest() {
		try {
			doTest();
		}
		catch(Exception ex) {
			System.out.println(ex);
		}
	}
	private static void invokeDoTest() throws Exception{
		doTest();
	}

	public static void main(String[] args){
		callDoTest();
		try {
			invokeDoTest();
		}
		catch(Exception ex) {
			System.out.println(ex);
		}

	}

}







