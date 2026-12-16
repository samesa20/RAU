package a1volumen.und.flaecheberechnungen;

public class A4Quaders {

	public static void main(String[] args) {
		int volumen = volumen(3, 4, 5);
		System.out.println(volumen);
	}
	
	public static int volumen(int a, int b, int c) { 
		return a * b * c;
	}

}
