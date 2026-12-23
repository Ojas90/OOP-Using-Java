package io_programming;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class BufferedInputStreamExampleMain {

	public static void main(String[] args) {
		String filePath = "./src/resources/cartoons.txt";
		try(
				FileInputStream fin = new FileInputStream(filePath);
				BufferedInputStream bin = new BufferedInputStream(fin)
				){
			while(true) {
				int charValue = bin.read();//Stream is getting used
				if(charValue == -1)//Checking for EOF
					break;
				char ch = (char)charValue;
				System.out.print(ch);
			}
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
