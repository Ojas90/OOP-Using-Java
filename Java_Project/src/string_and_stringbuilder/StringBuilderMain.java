package string_and_stringbuilder;

public class StringBuilderMain {

	public static void main(String[] args) {
		StringBuilder builder = new StringBuilder();//Creates an empty builder.
		builder.append("Current time is ");
		builder.append(5.25);//double
		builder.append(" pm. Today ");
		builder.append(4);//int
		builder.append(" topics are covered. Java is simple right? ");
		builder.append(true);//boolean
		System.out.println(builder);
		
		String finalData = builder.toString();
		System.out.println(finalData);

	}

}
