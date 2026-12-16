package k04_kontrollstrukturen;

public class Theorie_Kontrollstrukturen {
	public static void main(String[] args) {
		int x = 1;
		
		if (x == 0) {
			System.out.println("Es ist True!");
		}else {
			System.out.println("Es ist False!");
		}
		
		System.out.println("");
		System.out.println("boolescher Ausdruck");
		// (boolescher Ausdruck) ? AusgabewertTrue : AusgabewertFalse;
		String gender = "männlich";
		
		System.out.println("");
		System.out.println("erste Version");
		//1. Version
		if (gender.equals("männlich")) {
			System.out.println("Sehr geehrter Herr");
		}else {
			System.out.println("Sehr geehrte Frau");
		}
	
		System.out.println("");
		System.out.println("zweitte Version");
		//2.Version
		System.out.println( (gender.equals("männlich")) ? "Sehr geerhter Herr" : "Sehr geehrte Frau");
		
		System.out.println("");
		System.out.println("Switch");
		//Switch
		int myIntWert = 0;
		
		switch (myIntWert) {
		case 0 :
			System.out.println("Mein Wert ist 0.");
			break;
		
		case 1 :
			System.out.println("Mein Wert ist 1.");
			break;
			
		case 2 :
			System.out.println("Mein Wert ist 1 oder 2.");
			break;
			
		default :
			System.out.println("Ich habe einen anderen Wert.");
		}
		
		System.out.println("");
		System.out.println("for-Schleife");
		//for-Schleife
		for( int i=0; i <= 3; i++) {
			System.out.println(i);
		}
		
		System.out.println("");
		System.out.println("while-Schleife");
		//while-Schleife
		int i = 4;
		
		while(i<10) {
			System.out.println(i);
			i++;
		}
		
		System.out.println("");
		System.out.println("do-Schleife");
		//do-Schleife
		int a = 5;
		
		do {a++; System.out.println(a);} while (a < 10);
		
		
		
	}
}
