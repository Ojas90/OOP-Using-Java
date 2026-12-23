package io_programming;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class AllPersonsDeserializationExampleMain {

	public static void main(String[] args) {
		String filePath = "./src/resources/all_persons.txt";
		try(
				FileInputStream fin = new FileInputStream(filePath);
				ObjectInputStream in = new ObjectInputStream(fin)
				){
			Object obj = in.readObject();
			Person[] allAvailablePersons = (Person[])obj;
			for(Person currentPerson : allAvailablePersons)
				System.out.println(currentPerson);
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
