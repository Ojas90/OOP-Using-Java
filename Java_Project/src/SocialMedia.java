
public class SocialMedia {
	private String name;
	private int userCount;//Millions
	
	public void assignValues(String v_name, int v_count) {
		name = v_name;
		userCount = v_count;
	}
	public String retrieveValues() {
		String data = 
		"Name: " + name + 
		"\nUser Count (Millions): " 
		+ userCount;
		return data;
	}
	
	
	
	
}





