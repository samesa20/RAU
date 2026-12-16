package a1volumen.und.flaecheberechnungen;

public class A6Zylinders {
	private static final double PI = 3.141492653589;
	
	public static void main(String[] args) {
		double volumen = volumenZylinders(4, 5);
		System.out.println(volumen);

	}
	
	public static double volumenZylinders (double r, double h) {
		return PI * r * r * h;
	}

}
