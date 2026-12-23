package java_api_enhancements;

public class TextBlockExample {

	public static void main(String[] args) {
		String content = 
		"Today OOP using Java\nmodule will get over\nNew module will be DS";
		System.out.println(content);
		
		String anotherContent = """
				Java is awesome.
				Python is great
				Angular is beutiful
				""";
		System.out.println(anotherContent);

	}

}
