package minimumundmaximum;

public class A1 {

	public static void main(String[] args) {
		int minimumnumber = minimum(6, 6);

	}

	public static int minimum(int number1, int number2) {
		if (number1 > number2) {
			System.out.println(number2);
			return number2;
		} else if (number2 > number1) {
			System.out.println(number1);
			return number1;
		} else {
			System.out.println("Beide sind gleich");
			return number1;
		}
	}

}
