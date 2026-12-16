package k04_kontrollstrukturen;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class A7DreiMinutenEi {

	public static void main(String[] args) throws InterruptedException {
		
		Scanner scanner = new Scanner(System.in);
	
		
		System.out.println("Wie lange möchten Sie Ihren Timer zum Eierkochen einstellen? ");
		System.out.print("Möchten Sie es in Minuten oder Sekunden eingeben? [m/s] (m für Minuten und s für Sekunden): ");
		
		String minutesOrSeconds = scanner.next();
		
		int presentTime = 0;
		
		if (minutesOrSeconds.equals("m")) {
			
			System.out.print("Wie viele Minuten möchten Sie Ihren Timer zum Eierkochen einstellen? ");
			int minutes = scanner.nextInt();
			
			minutes *= 60;
			
			System.out.println("Timer " + minutes + " Sekunden gestartet");
			
			do {
				for(int i = 0; i < 30; i++) {
					System.out.print(". ");
					TimeUnit.SECONDS.sleep(1);
					presentTime += 1;
				}
				System.out.print(presentTime + " sekunden abgelaufen");
				System.out.println("");
			} while (presentTime < minutes);
			System.out.println("Die Zeit ist abgelaufen!!!");
			
		}else if(minutesOrSeconds.equals("s") ) {
			
			System.out.print("Wie viele Sekunden möchten Sie Ihren Timer zum Eierkochen einstellen? ");
			int seconds = scanner.nextInt();
			
			System.out.println("Timer " + seconds + " Sekunden gestartet");
			
			do {
				for(int i = 0; i < 30; i++) {
					System.out.print(". ");
					TimeUnit.SECONDS.sleep(1);
					presentTime += 1;
				}
				System.out.print(presentTime + " sekunden abgelaufen");
				System.out.println("");
			} while (presentTime < seconds);
			System.out.println("Die Zeit ist abgelaufen!!!");
			
		}else {
			System.out.println("Bitte geben Sie einen gültigen Buchstaben [m/s] ein!!");
		}
		
	}

}
