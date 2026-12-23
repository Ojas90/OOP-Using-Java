package exception_handling;

public class NameCatalog {
	private static String[] allNames = 
		{"Vicky", "Varun","Kriti","Deepika","Ranveer"};
	
	public static int getPosition(String name) throws NameNotFoundException{
		int position = -1;
		int size = allNames.length;
		for(int index = 0;index < size; index++) {
			String currentName = allNames[index];
			if(name.equals(currentName)) {
				position = index;
				break;
			}			
		}
		if(position == -1) {
			NameNotFoundException nx = 
				new NameNotFoundException(name, "Unable to find name in the catalog");
			throw nx;
		}
		return position;
	}
}
