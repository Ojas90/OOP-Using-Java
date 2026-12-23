
public class ArrayOperationsMain {
	
	private static int[] getNameLenghts(String[] namesCopy) {
		int size = namesCopy.length;
		int[] nameLengths = new int[size];
		int index = 0;
		for(String name : namesCopy) {
			int currentLength = name.length();
			nameLengths[index] = currentLength;
			index++;
		}
		return nameLengths;
	}
	public static void main(String[] args) {
		String[] names = 
		{"Rajeev", "Aparna", "Vivek", "Amruta", "Dinesh", "RajKiran", "RajKamal"};
//          6         6         5        6         6         8           8
		int[] allLengths = getNameLenghts(names);
		for(int len : allLengths)
			System.out.println(len);
	}

}
