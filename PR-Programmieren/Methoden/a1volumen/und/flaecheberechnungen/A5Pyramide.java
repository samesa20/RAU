package a1volumen.und.flaecheberechnungen;

public class A5Pyramide {

	public static void main(String[] args) {
		double volumen = volumenPyramide(3, 4, 5);
		System.out.println(volumen);

	}
	
	public static double volumenPyramide(double a, double b, double h) {
		return 1.0 / 3.0  * a * b * h;
	}

}
