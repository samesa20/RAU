/*
* Zeitrechner: Die Anzahl Stunden und Minuten werden eingelesen und das Ergebnis wird in
* Stunden umgewandelt (2 Stunden und 30 Minuten in 2.5 Stunden)
*
* @author Saffet Inan
* @version 1.0
*/

package k04_kontrollstrukturen;

import java.util.Scanner;

public class A2Zeitrechner1 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int hours;
		
		//beide whiles kann man in einem methode schreiben.
		while (true) {
			System.out.print("Bitte Stunden in ganzen Zahl eingeben: ");
			if (scanner.hasNextInt()) {
				hours = scanner.nextInt();
				break;
			}else {
				System.out.println("Bittee eine ganze Zahl eingeben!!!");
				//liest die falsche Eingabe und entfernt sie. Dadurch kann die User nochmal eingeben.
				scanner.next();
			}
		}
		
		int minutes;
		
		while (true) {
			System.out.print("Bitte Minuten in ganzen Zahlen eingeben: ");
			if (scanner.hasNextInt()) {
				minutes = scanner.nextInt();
				break;
			}else {
				System.out.println("Bittee eine ganze Zahl eingeben!!!");
				scanner.next();
			}
		}
		
		double totalHours = hours + (minutes / 60.0);
		
		System.out.println("Ergebnis ist " + totalHours + " Stunden");		
		
		scanner.close();
	}

}
