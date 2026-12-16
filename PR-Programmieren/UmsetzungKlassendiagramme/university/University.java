package university;

public class University {

	public static void main(String[] args) {

		// Student erfassen
		Student studentMuster = new Student("Hans Muster", "Glarus", "01.01.1999", 333, true);
		
		Student studentMauer = new Student("Peter Maurer", "Chur", "02,02,2000", 444, true);
		
		Student studentAlig = new Student("Anne Alig", "Zermatt", "03.03.2023", 0, false);
		
		// Mitarbeiter erfassen
		Angestellter angestellteMeyer = new Angestellter("Tobias Meyer", "Elm", "02.10.1989", 123, 1500, "Glarner Kantonalbank");
		
		// Ausweis drucken
		studentMuster.druckeAusweis();
		System.out.println("");
		studentMauer.druckeAusweis();
		System.out.println("");
		studentAlig.druckeAusweis();
		System.out.println("");
		
		// Gehalt überweisen
		angestellteMeyer.ueberweiseGehalt();
	}
}
