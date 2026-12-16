package methoden;

public class A18FunktionenMitRückgabewert {
	public static void main(String[] args) {
		double result = average(4, 5);
		System.out.println(result);
	}
	
	public static double average(double firstNumber, double secondNumber) {
		return (firstNumber + secondNumber) / 2.0;
	}
}
