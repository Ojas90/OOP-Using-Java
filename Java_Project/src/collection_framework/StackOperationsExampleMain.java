package collection_framework;

import java.util.Stack;

public class StackOperationsExampleMain {

	public static void main(String[] args) {
		Stack stItems = new Stack();
		stItems.push("Pen");
		stItems.push("Pencil");
		stItems.push("Eraser");
		stItems.push("Ruler");
		stItems.push("Drafter");
		for(Object obj : stItems)
			System.out.println(obj);
		System.out.println("Current Size: " + stItems.size());
		System.out.println("----------------------");
		Object poppedObject = stItems.pop();
		System.out.println("Popped Object: " + poppedObject);
		System.out.println("Current Size: " + stItems.size());
		System.out.println("----------------------");
		Object peekedObject = stItems.peek();
		System.out.println("Peeked Object: " + peekedObject);
		System.out.println("Current Size: " + stItems.size());
	}

}






