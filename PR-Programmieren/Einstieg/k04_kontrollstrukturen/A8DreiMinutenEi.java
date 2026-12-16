package k04_kontrollstrukturen;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class A8DreiMinutenEi {

	public static void main(String[] args) throws InterruptedException {
		
		Scanner scanner = new Scanner(System.in);
	
		
		System.out.println("Wie lange möchten Sie Ihren Timer zum Eierkochen einstellen? ");
		System.out.print("Möchten Sie es in Minuten oder Sekunden eingeben? [m/s] (m für Minuten und s für Sekunden): ");
		
		String minutesOrSeconds = scanner.next();
		int totalSeconds = 0;
		
		
		if (minutesOrSeconds.equals("m")) {
			
			System.out.print("Wie viele Minuten möchten Sie Ihren Timer zum Eierkochen einstellen? ");
			
			int minutes = scanner.nextInt();
			totalSeconds = minutes * 60;
			
		}else if(minutesOrSeconds.equals("s") ) {
			
			System.out.print("Wie viele Sekunden möchten Sie Ihren Timer zum Eierkochen einstellen? ");
			totalSeconds = scanner.nextInt();
			
		}else {
			System.out.println("Bitte geben Sie einen gültigen Buchstaben [m/s] ein!!");
			return;
		}
		System.out.println("Timer " + totalSeconds + " Sekunden gestartet");
		
		for (int i = 30; i <= totalSeconds; i += 30) {
			
			for (int j = 0; j < 30; j++) {
				System.out.print(". ");
				TimeUnit.SECONDS.sleep(1);
			}
			System.out.println(" " + i + " Sekunden abgelaufen");
		}
		System.out.println("Die Zeit ist abgelaufen");
		
	scanner.close();	
	}

}
