package garten;

public class Garten {
	public static void main(String[] args) {
		Eiche eiche1 = new Eiche("Eiche", 45, 12.5);
		Eiche eiche2 = new Eiche("Eiche", 35, 10.9);
		Eiche eiche3 = new Eiche("Eiche", 55, 15.5);
		Nussbaum nussbaum = new Nussbaum("Nussbaum", 30, 9.8);
		Tanne tanne1 = new Tanne("Tanne",60 ,18.5);
		Tanne tanne2 = new Tanne("Tanne",120, 48.5);
		Laerche laerche = new Laerche("Lärche",25 ,14.9);
		
		System.out.println(eiche1.toString());
		System.out.println("");
		System.out.println(eiche3.toString());
		System.out.println("");
		System.out.println(eiche2.toString());
		System.out.println("");
		System.out.println(nussbaum.toString());
		System.out.println("");
		System.out.println(tanne1.toString());
		System.out.println("");
		System.out.println(tanne2.toString());
		System.out.println("");
		System.out.println(laerche.toString());
	}
}
