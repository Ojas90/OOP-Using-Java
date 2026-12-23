package io_programming;

import java.io.FileInputStream;

public class FileReadUsingTryWithResourcesExampleMain {

	public static void main(String[] args) {
		String filePath = "./src/resources/cartoons.txt";
		try(FileInputStream fin = new FileInputStream(filePath)){
			while(true) {
				int charValue = fin.read();//Stream is getting used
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
