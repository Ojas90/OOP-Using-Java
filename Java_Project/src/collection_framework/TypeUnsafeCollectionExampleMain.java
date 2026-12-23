package collection_framework;

import java.util.ArrayList;
import java.util.List;

public class TypeUnsafeCollectionExampleMain {

	public static void main(String[] args) {
		List cities = new ArrayList();
		cities.add("Mumbai");
		cities.add("Pune");
		cities.add("Nashik");
		cities.add("Kolhapur");
		cities.add("Solapur");
		cities.add(100);
		for(Object obj : cities) {
			String city = (String)obj;
			System.out.println(city.toUpperCase());
		}

	}

}





