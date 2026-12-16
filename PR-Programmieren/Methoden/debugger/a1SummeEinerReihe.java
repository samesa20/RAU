package debugger;

public class a1SummeEinerReihe {

	public static void main(String[] args) {
		summe(6);
	}
	
	public static int summe (int number) {
		int ergebnis = 0;
		for (int i = 1; i <= number; i++) {
			ergebnis = ergebnis + i;
			System.out.print(i);
			//
			if (i < number) {
				System.out.print(" + ");
			}
		}
		System.out.println();
		System.out.println("Das Ergebnis ist " + ergebnis);
		return ergebnis;
	}

}
