
public class Outer {
	private int x = 10;
	private static int y = 20;
	
	public void showMessage() {
		class Message {//Outer$1Message.class
			String getMessage(String name, String message) {
				return message + " " + name;
			}
		}
		Message msgObj = new Message();
		String greeting = msgObj.getMessage("Jack", "Hello");
		System.out.println(greeting);
	}
	
	
	public static class StaticInner {//Outer$StaticInner.class
		public void print() {
			//System.out.println(x);//Error because 'x' is non-static
			System.out.println("Y = " + y);
		}
	}	
	public class Nested {//Outer$Nested.class
		public void display() {
			System.out.println("X = " + x);
			System.out.println("Y = " + y);
		}
	}	
	
}





