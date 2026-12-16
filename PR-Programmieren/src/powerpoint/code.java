package powerpoint;

import java.util.Scanner;

public class code {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Wie heisst du?");
		String Name = scanner.nextLine();
		
		System.out.println("Du heisst: " + Name);
	}
}
