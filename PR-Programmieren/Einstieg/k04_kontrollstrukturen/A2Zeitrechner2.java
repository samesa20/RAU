package k04_kontrollstrukturen;

import java.util.Scanner;

public class A2Zeitrechner2 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Bitte geben Sie die Stunde ein z.B.(2.5): ");
		
		double totalHours = scanner.nextDouble();
		
		int hours = (int) totalHours;
		double minutes1 = (totalHours % 1) * 60;
		int minutes = (int) minutes1;
		
		System.out.println(totalHours + " Stunden sind: " + hours + " Stunden und " + minutes + " Minuten.");
		
	}

}
