package methoden;

public class A19Primzahlen {
	public static void main(String[] args) {
		int testValue = 7;
		if (isPrime(testValue)) {
			System.out.println(testValue + " ist Primzahl");
		} else {
			System.out.println(testValue + " ist keine Primzahl");
		}

		testValue = 9;
		if (isPrime(testValue)) {
			System.out.println(testValue + " ist Primzahl");
		} else {
			System.out.println(testValue + " ist keine Primzahl");
		}

		System.out.println();

		// 3. Die ersten 100 Primzahlen ausgeben
		int primeCount = 0;
		int number = 2;

		while (primeCount < 100) {
			if (isPrime(number)) {
				System.out.print(number + " ");
				primeCount++;
			}
			number++;
		}
	}
	
	public static boolean isPrime(int n) {
		if (n < 2) {
			return false;
		}
		
		for (int divisor = 2; divisor < n; divisor++) {
			if (n % divisor == 0) {
				return false;
			}
		}
		return true;
	}
}
