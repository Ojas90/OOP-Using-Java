package io_programming;

import java.io.InputStream;
import java.util.Scanner;

public class AcceptUserInputExampleMain {

	public static void main(String[] args) {
		InputStream keyBoard = System.in;
		try(
				Scanner scr = new Scanner(keyBoard)
				){
			System.out.println("Enter your full name: ");
			String fullName = scr.nextLine();
			System.out.println("Enter age: ");
			int age = scr.nextInt();
			System.out.println("Enter weight (Kg): ");
			float weight = scr.nextFloat();
			System.out.println("Here are the details:");
			System.out.println("Full Name: " + fullName);
			System.out.println("Age: " + age + " years");
			System.out.println("Weight: " + weight + " Kg.");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}

	}

}
