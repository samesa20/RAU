package schleifen;

public class A11Phänomen {
	public static void main(String[] args) {
		double t = Math.random();
		int steps = 0;

		while (t != 0) {
			if (t < 1) {
				t = t * 2;
			} else {
				t = t - 1;
			}
			steps++;
		}

		System.out.println("Nach " + steps + " Schirtte t = " + t);
	}
}
