package analysen;

public class A4Minimum {
	
	static final int SIZE = 5000;

	public static void main(String[] args) {

		int[] numbers = new int[SIZE];
		int seed = 1000;
		int rand = -47;
		for (int i = 0; i < numbers.length; i++) {
			rand = (rand * 381 + 1) % seed;
			numbers[i] = rand;
		}
		
		int minimum = numbers[0];
		
		for (int i = 0; i < numbers.length; i++) {
			if(numbers[i] < minimum) {
				minimum = numbers[i];
			}
		}
		System.out.println("Die kleinste Zahl " + minimum);
	}
}