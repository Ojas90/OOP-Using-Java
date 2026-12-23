package java_api_enhancements;

public class PatternMatchingInstanceofExample {

	private static void doProcess(Object obj) {
		if(obj instanceof String) {
			String str = (String)obj;
			System.out.println(str.toUpperCase());
		}
	}
	private static void doProcessAgain(Object obj) {
		if(obj instanceof String str) {
			System.out.println(str.toUpperCase());
		}
	}
	public static void main(String[] args) {
		doProcess("Welcome");
		doProcessAgain("Hello");
	}

}
