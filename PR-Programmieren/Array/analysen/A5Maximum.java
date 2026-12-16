package analysen;

public class A5Maximum {
	static final int SIZE = 5000;

	public static void main(String[] args) {

		int[] numbers = new int[SIZE];
		int seed = 1000;
		int rand = -47;
		for (int i = 0; i < numbers.length; i++) {
			rand = (rand * 381 + 1) % seed;
			numbers[i] = rand;
		}
		
		int maximum = numbers[0];
		
		for (int i = 0; i < numbers.length; i++) {
			if(numbers[i] > maximum) {
				maximum = numbers[i];
			}
		}
		System.out.println("Die grösste Zahl " + maximum);
	}
}
