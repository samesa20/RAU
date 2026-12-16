package k04_vergleichsoperatorenundboolescheoperatoren;

public class A1 {

	public static void main(String[] args) {
		
		int a = 1;
		int b = 2;
		int c = 3;
		
		System.out.print("Ausdruck a == b: ");
		System.out.println(a==b);
		
		System.out.print("Ausdruck a != b: ");
		System.out.println(a!=b);
		
		System.out.print("Ausdruck b < 10: ");
		System.out.println(b < 10);
		
		System.out.print("Ausdruck c >= 3: ");
		System.out.println(c >= 3);
		
		System.out.print("Ausdruck 1 >= 1 && 2 == 3: ");
		System.out.println(1 >= 1 && 2 == 3);
		
		System.out.print("Ausdruck 1 == 0 || 3 == 3: ");
		System.out.println(1 == 0 || 3 == 3);
		
		System.out.print("Ausdruck !(1 == 0): ");
		System.out.println(!(1 == 0));
	}

}
