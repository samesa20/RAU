package k04_kontrollstrukturen;

import java.util.Scanner;

public class A3Monatsumrechner {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Bitte geben Sie eine Monatsnummer ein (1 bis 12):");
		int month = scanner.nextInt();
		
		while (month <1 || month >= 13) {
			System.out.print("Die Zahl " + month + " ist keine Monatszahl. Bitte geben Sie ein Monatzahl ein! Es muss zwischen 1 und 12 sein: ");
			month = scanner.nextInt();
		}
		
		switch (month) {
			case 1 :
				System.out.println("Der " + month + ". Monat ist Januar.");
				break;
			case 2 :
				System.out.println("Der " + month + ". Monat ist Februar.");
				break;
			case 3 :
				System.out.println("Der " + month + ". Monat ist März.");
				break;
			case 4 :
				System.out.println("Der " + month + ". Monat ist April.");
				break;
			case 5 :
				System.out.println("Der " + month + ". Monat ist Mai.");
				break;
			case 6 :
				System.out.println("Der " + month + ". Monat ist Juni.");
				break;
			case 7 :
				System.out.println("Der " + month + ". Monat ist Juli.");
				break;
			case 8 :
				System.out.println("Der " + month + ". Monat ist August.");
				break;
			case 9 :
				System.out.println("Der " + month + ". Monat ist September.");
				break;
			case 10 :
				System.out.println("Der " + month + ". Monat ist Oktober.");
				break;
			case 11 :
				System.out.println("Der " + month + ". Monat ist November.");
				break;
			case 12 :
				System.out.println("Der " + month + ". Monat ist Dezember.");
				break;
		}
		
	}

}
