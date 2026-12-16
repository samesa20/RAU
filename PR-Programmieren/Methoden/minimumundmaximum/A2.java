package minimumundmaximum;

public class A2 {

	public static void main(String[] args) {
		int maximumNumber = maximum(68, 6);

	}

	public static int maximum(int number1, int number2) {
		if (number1 < number2) {
			System.out.println(number2);
			return number2;
		} else if (number2 < number1) {
			System.out.println(number1);
			return number1;
		} else {
			System.out.println("Beide sind gleich");
			return number1;
		}
	}

}
