package fallunterscheidung;

import java.util.Scanner;

public class A6Alternativen1 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Bitte geben Sie eine negative oder positive Zahl ein: ");
		int number = scanner.nextInt();
		
		if (number < 0) {
			System.out.println("Diese Nummer ist negativ");
		}else if(number > 0) {
			System.out.println("Diese Nummer ist positiv");
		}else {
			System.out.println("Diese Nummer ist 0");
		}
	
	
	scanner.close();
	}
}
