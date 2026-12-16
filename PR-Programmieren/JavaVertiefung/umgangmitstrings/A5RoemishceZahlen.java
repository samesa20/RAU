package umgangmitstrings;

public class A5RoemishceZahlen {
	public static void main(String[] args) {
		System.out.println(romanToDecimal("XII")); 
		System.out.println(romanToDecimal("VI"));  
	}

	static int romanToDecimal(String s) {
		int sum = 0;

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);

			switch (c) {
				case 'M':
				case 'm':
					sum = sum + 1000;
					break;
				case 'D':
				case 'd':
					sum = sum + 500;
					break;
				case 'C':
				case 'c':
					sum = sum + 100;
					break;
				case 'L':
				case 'l':
					sum = sum + 50;
					break;
				case 'X':
				case 'x':
					sum = sum + 10;
					break;
				case 'V':
				case 'v':
					sum = sum + 5;
					break;
				case 'I':
				case 'i':
					sum = sum + 1;
					break;
				default:
					break;
			}
		}

		return sum;
	}
}
