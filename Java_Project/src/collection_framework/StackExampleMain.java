package collection_framework;

import java.util.Stack;

import io_programming.Person;

public class StackExampleMain {

	public static void main(String[] args) {
		Stack dataValues = new Stack();
		dataValues.add("Welcome to Collections");
		dataValues.add("AI is booming");
		dataValues.add(new Person("Amitabh", "Bachchan", 85));
		int myMarks = 345;
		dataValues.add(myMarks);//Auto-Boxing add(new Integer(myMarks))
		float myPercentage = 86.23f;
		dataValues.add(myPercentage);
		boolean pass = true;
		dataValues.add(pass);
		dataValues.add(345);
		dataValues.add("Welcome to Collections");
		
		int size = dataValues.size();
		for(int index=0;index<size;index++) {
			Object val = dataValues.get(index);
			System.out.println(val);
		}
		System.out.println("---------------------");
		for(Object obj : dataValues)
			System.out.println(obj);
		
		

	}

}









