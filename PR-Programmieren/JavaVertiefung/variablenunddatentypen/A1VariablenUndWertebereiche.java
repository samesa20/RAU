package variablenunddatentypen;

public class A1VariablenUndWertebereiche {

	public static void main(String[] args) {
		
		//mit long gibt 1 Billion aber mit int geht nicht weil es nachher mehr als 32 bit ist 
		long result = 1000000L * 1000000;
		System.out.println(result);
		
		System.out.println(0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 + 0.1 - 1.0);
		
	}
}
