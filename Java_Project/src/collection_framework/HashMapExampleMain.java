package collection_framework;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapExampleMain {

	public static void main(String[] args) {
		Map<String, Country> countryMap = new HashMap<>();
		Country ind = new Country();
		Country us = new Country("USA", "Washington");
		Country jpn = new Country("Japan", "Tokyo");
		Country ger = new Country("Germany", "Berlin");
		Country fra = new Country("France", "Paris");
		
		countryMap.put("IND", ind);
		countryMap.put("US", us);
		countryMap.put("JPN", jpn);
		countryMap.put("GER", ger);
		countryMap.put("FRA", fra);
		
		//Fetching set of keys from Map
		Set<String> allKeys = countryMap.keySet();
		for(String currentKey : allKeys) {
			Country currentValue = countryMap.get(currentKey);
			System.out.println("Key: " + currentKey);
			System.out.println("Value: " + currentValue);
			System.out.println("--------------------------");
		}
		System.out.println("===============================================================");
		//Fetching set of entries from Map
		Set<Map.Entry<String, Country>> setOfEntries =
		countryMap.entrySet();
		for(Map.Entry<String, Country> currentEntry : setOfEntries) {
			String currentKey = currentEntry.getKey();
			Country currentValue = currentEntry.getValue();
			System.out.println("Key: " + currentKey);
			System.out.println("Value: " + currentValue);
			System.out.println("--------------------------");
		}
		System.out.println("===============================================================");
		//Fetching values directly
		Collection<Country> allCountries = countryMap.values();
		for(Country currentCountry : allCountries)
			System.out.println(currentCountry);

	}

}









