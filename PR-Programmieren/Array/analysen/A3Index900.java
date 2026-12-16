package analysen;

public class A3Index900 {

	static final int SIZE = 5000;

	public static void main(String[] args) {

		int[] numbers = new int[SIZE];
		int seed = 1000;
		int rand = -47;
		for (int i = 0; i < numbers.length; i++) {
			rand = (rand * 381 + 1) % seed;
			numbers[i] = rand;
		}
		
		int index = -1;
		
		for (int i = 0; i < numbers.length; i++) {
			if(numbers[i] == 900) {
				index = i;
				break;
			}
		}
		System.out.println("Die Zahl 900 kommt als erstes in " + index + ". Index");
	}
}

