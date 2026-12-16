package university;

public class Student extends Person {

	private int studentenNr;
	private boolean isImmatrikulation;

	public Student(String name, String adresse, String geburtsdatum, int studentenNr, boolean isImmatrikulation) { // Konstruktor
		super(name, adresse, geburtsdatum);
		this.studentenNr = studentenNr;
		this.isImmatrikulation = isImmatrikulation;
	}

	public void druckeAusweis() {
		System.out.println("Vor-/Nachname: " + getName());
		System.out.println("Adresse: " + getAdresse());
		System.out.println("Geburtsdaturm: " + getGeburtsdatum());
		System.out.println("Studentennummer: " + getStudentenNr());
		System.out.println("Immatrikulation: " + isImmatrikulation());
	}

	public int getStudentenNr() {

		return studentenNr;
	}

	public void setStudentenNr(int studentenNr) {
		this.studentenNr = studentenNr;
	}

	public boolean isImmatrikulation() {

		return isImmatrikulation;
	}

	public void setImmatrikulation(boolean isImmatrikulation) {
		this.isImmatrikulation = isImmatrikulation;
	}
}
