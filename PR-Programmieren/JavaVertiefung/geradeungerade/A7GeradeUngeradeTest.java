package geradeungerade;

import java.util.Scanner;

public class A7GeradeUngeradeTest {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Gib eine ganze Zahl ein: ");
		int number = scanner.nextInt();

		if (number % 2 == 0) {
			System.out.println("gerade");
		} else {
			System.out.println("ungerade");
		}

		scanner.close();
	}
}
