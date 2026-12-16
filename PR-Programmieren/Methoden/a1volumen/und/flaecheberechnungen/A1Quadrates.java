package a1volumen.und.flaecheberechnungen;

public class A1Quadrates {

	public static void main(String[] args) {
		
		A1Quadrates quadrates = new A1Quadrates();
		
		int value = quadrates.flaecheQuadrat(5);
		System.out.println(value);
		
		int umfang = quadrates.umfangQuadrat(5);
		System.out.println(umfang);
	}
	
	public int flaecheQuadrat(int a) {
		return a*a;
	}
	
	public int umfangQuadrat(int a) {
		return 4*a;
	}
}
