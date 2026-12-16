package ausdruecke.operanden.operatoren;

public class A5bedingungsoperator {

	public static void main(String[] args) {
		double number = -3.14159;
		double abs = number < 0 ? -1 * number : number;
		System.out.println(abs);
	}

}
