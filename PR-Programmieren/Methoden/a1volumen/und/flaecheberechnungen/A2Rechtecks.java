package a1volumen.und.flaecheberechnungen;

public class A2Rechtecks {

	public static void main(String[] args) {
		int flaeche = flaecheRechtecks(4,5);
		int umfang = umfangRechtecks(4,5);
		
		System.out.println(flaeche);
		System.out.println(umfang);

	}
	public static int flaecheRechtecks (int a, int b) {
		return a*b;
	}
	
	public static int umfangRechtecks (int a, int b) {
		return 2 * a + 2 * b;
	}
	
}	

