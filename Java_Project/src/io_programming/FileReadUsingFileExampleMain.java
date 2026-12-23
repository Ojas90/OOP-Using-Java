package io_programming;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;

public class FileReadUsingFileExampleMain {

	public static void main(String[] args) {
		String filePath = "./src/resources/cartoons.txt";
		File file = new File(filePath);
		if(file.isFile() && file.exists()) {
			long fileSize = file.length();
			byte[] data = new byte[(int)fileSize];
			try(
					FileInputStream fin = new FileInputStream(file);
					BufferedInputStream bin = new BufferedInputStream(fin)
					){
				bin.read(data);
				String fileData = new String(data);
				System.out.println(fileData);
			}
			catch(Exception ex) {
				ex.printStackTrace();
			}
		}
		else
			System.out.println("Unable to proceed because the given path is invalid");

	}

}
