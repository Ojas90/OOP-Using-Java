package io_programming;

import java.io.FileInputStream;
import java.io.IOException;


public class FileReadExampleMain {

	public static void main(String[] args) {
		String filePath = "./src/resources/cartoons.txt";
		FileInputStream fin = null;
		try {
			fin = new FileInputStream(filePath);//Stream is opened for reading
			while(true) {
				int charValue = fin.read();//Stream is getting used
				if(charValue == -1)//Checking for EOF
					break;
				char ch = (char)charValue;
				System.out.print(ch);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			try {
				fin.close();//Stream is closed
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}
