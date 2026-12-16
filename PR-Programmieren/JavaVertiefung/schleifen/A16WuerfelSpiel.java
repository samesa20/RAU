package schleifen;

public class A16WuerfelSpiel {
	public static void main(String[] args) {
		int rounds = 1000;
		int balanceCents = 0;
		
		for (int round = 0; round < rounds; round++) {
			int die1 = (int) (Math.random() * 6) + 1;
			int die2 = (int) (Math.random() * 6) + 1;
			int sum = die1 + die2;
			
			if(sum==12) {
				balanceCents += 150;
			} else if(sum == 11) {
				balanceCents += 100;
			} else if(sum == 10) {
				balanceCents += 50;
			} else if(sum >= 7 && sum <= 9) {
				balanceCents += 0;
			} else {
				balanceCents -= 50;
			}
		}
		double balanceEuros = balanceCents / 100.0;
		System.out.printf("Ergebnis nach " + rounds + " Spielen: " + balanceEuros + "Euro");
	}
}
