package ausdruecke.operanden.operatoren;

import java.util.Scanner;

public class A4Geldberechner {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Wie viele 1-Cent-Münzen hast du : ");
		int oneCentCount = scanner.nextInt();
		
		System.out.print("Wie viele 2-Cent-Münzen hast du : ");
		int twoCentCount = scanner.nextInt();
		
		System.out.print("Wie viele 5-Cent-Münzen hast du : ");
		int fiveCentCount = scanner.nextInt();
		
		System.out.print("Wie viele 10-Cent-Münzen hast du : ");
		int tenCentCount = scanner.nextInt();
		
		int totalCount = oneCentCount + (twoCentCount * 2) + (fiveCentCount * 5) + (tenCentCount * 10);
		System.out.println("Sie haben total " + totalCount + " Cents.");
		
		scanner.close();
	}

}
