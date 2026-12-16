package k04_kontrollstrukturen;

import java.util.Scanner;

public class A4Selbstlaute {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Bitte geben Sie einen Buchstaben ein: ");
		String letters = scanner.next();
		
		
		switch (letters) {
	    case "a", "e", "i", "o", "u", "A", "E", "I", "O", "U":
	        System.out.println("Selbstlaut");
	        break;
	        
	    default:
	        System.out.println("Kein Selbstlaut");
	        break;
	}
		
		/*if() {
			System.out.println(letter + " ist Selbstlaut");
		}else {
			System.out.println(letter + " ist kein Selbstlaut");
		}
		*/
	}

}
