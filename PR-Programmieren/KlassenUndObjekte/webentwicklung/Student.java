package webentwicklung;

public class Student {
	public int id;
	public String firstname;
	public String lastname;
	public Date birthday;

	public String toString() {
		return "ID: " + id 
				+ ", Vorname: " + firstname 
				+ ", Nachname: " + lastname 
				+ ", Geburtsdatum: " + birthday;
	}
}
