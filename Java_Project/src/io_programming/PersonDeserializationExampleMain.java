package io_programming;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class PersonDeserializationExampleMain {

	public static void main(String[] args) {
		String filePath = "./src/resources/person.txt";
		try(
				FileInputStream fin = new FileInputStream(filePath);
				ObjectInputStream in = new ObjectInputStream(fin)
				){
			Object obj = in.readObject();
			System.out.println(obj);
			Person pers = (Person)obj;
			System.out.println(pers.getFirstName());
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
