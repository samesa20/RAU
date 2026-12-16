package university;

public class Person {
	private String name;
	private String adresse;
	private String geburtsdatum;
	
	public Person(String name, String adresse, String geburtsdatum) { //ein Konstruktor, es wird aufgerufen wenn iwr ein Objekt erstellen
		this.name = name;
		this.adresse = adresse;
		this.geburtsdatum = geburtsdatum;
	}
	
	public void druckAdresse() {
		System.out.println(adresse);
	}

	public String getName() {
		
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAdresse() {
	
		return adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	public String getGeburtsdatum() {
		
		return geburtsdatum;
	}

	public void setGeburtsdatum(String geburtsdatum) {
		this.geburtsdatum = geburtsdatum;
	}
}
