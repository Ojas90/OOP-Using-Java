package io_programming;

import java.io.FileOutputStream;

public class FileWriteExampleMain {

	public static void main(String[] args) {
		String filePath = "./src/resources/games.txt";
		try(FileOutputStream fout = new FileOutputStream(filePath,true)){//Value true indicates APPEND mode is enabled
			String gamesData = "\n6. Table Tennis\n7. Baseball";
			byte[] data = gamesData.getBytes();
			fout.write(data);
			System.out.println("Data is written to file successfully.");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
