package analysen;

public class A1Anzal3er {

	static final int SIZE = 5000;

	public static void main(String[] args) {

		int[] numbers = new int[SIZE];
		int seed = 1000;
		int rand = -47;
		for (int i = 0; i < numbers.length; i++) {
			rand = (rand * 381 + 1) % seed;
			numbers[i] = rand;
		}

		int count = 0;

		for (int j = 0; j < numbers.length; j++) {
			if (numbers[j] == 3) {
				count++;
			}
		}
		System.out.println(count);
	}
}
