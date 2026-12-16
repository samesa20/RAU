package a1volumen.und.flaecheberechnungen;

public class A3Dreiecks {

	public static void main(String[] args) {
		double flaeche = flaecheDreiecks(3, 5);
		System.out.println(flaeche);
	}
	
	public static double flaecheDreiecks(double c, double hc) {
		return 0.5*c*hc;
	}
}

