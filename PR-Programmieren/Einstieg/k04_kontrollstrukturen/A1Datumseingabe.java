package k04_kontrollstrukturen;

import java.util.Scanner;

public class A1Datumseingabe {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Bitte geben Sie den aktuellen Tag ein (1-31): ");
		int day = scanner.nextInt();
		while (day < 1 || day >=32) {
			System.out.println("Bitte geben Sie den aktuellen Tag ein! Es muss zwischen 1 und 31 sein.");
			System.out.print("Bitte geben Sie den aktuellen Tag ein (1-31): ");
			day = scanner.nextInt();
		}
		
		System.out.print("Bitte geben Sie den aktuellen Monat ein (1-12): ");
		int month = scanner.nextInt();
		while (month <1 || month >= 13) {
			System.out.println("Bitte geben Sie den aktuellen Monat ein! Es muss zwischen 1 und 12 sein: ");
			System.out.print("Bitte geben Sie den aktuellen Monat ein (1-12): ");
			month = scanner.nextInt();
		}
		
		System.out.print("Bitte geben Sie den aktuelle Jahr ein (4 Zeichen): ");
		int year = scanner.nextInt();
		while (year != 2026) {
			System.out.println("Bitte geben Sie den aktuelle Jahr ein! Wir leben nicht im "+ year);
			System.out.print("Bitte geben Sie den aktuelle Jahr ein (4 Zeichen): ");
			year = scanner.nextInt();
		}
		
		System.out.println("Heute ist der " + day + "." + month + "." + year);
		
		scanner.close();
	}

}
