package a1volumen.und.flaecheberechnungen;

public class A7Kugel {
	
	private static final double PI = 3.141492653589;

	public static void main(String[] args) {
		double volumen = volumenKugel(3);
		System.out.println(volumen);

	}
	
	public static double volumenKugel(double r) {
		return 4.0 / 3.0 * PI * r * r * r;
	}

}
