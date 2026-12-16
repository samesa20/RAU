package university;

public class Angestellter extends Person {

	private int personalNr;
	private double gehalt;
	private String bank;
	
	public Angestellter(String name, String adresse, String geburtsdatum, 
			int personalNr, double gehalt, String bank) {
		super(name, adresse, geburtsdatum);
		this.personalNr = personalNr;
		this.gehalt = gehalt;
		this.bank = bank;	
	}
	
	public void ueberweiseGehalt() {
		System.out.println("Überweisung von " + getGehalt() 
		+ " CHF an " + getName() 
		+ " über " + getBank());
	}

	public int getPersonalNr() {
		
		return personalNr;
	}

	public void setPersonalNr(int personalNr) {
		this.personalNr = personalNr;
	}

	public double getGehalt() {
		
		return gehalt;
	}

	public void setGehalt(double gehalt) {
		this.gehalt = gehalt;
	}

	public String getBank() {
		
		return bank;
	}

	public void setBank(String bank) {
		this.bank = bank;
	}
}
