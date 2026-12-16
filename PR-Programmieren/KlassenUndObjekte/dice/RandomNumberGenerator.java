package dice;

public class RandomNumberGenerator {

	private int r;

	public RandomNumberGenerator() {
		r = 1;
	}

	public RandomNumberGenerator(int seed) {
		r = seed;
	}

	public int nextInt(int bound) {
		r = ((r * 25173) + 13849) % 65536;
		if (r < 0) {
			r = r + 65536;
		}
		return r % bound;
	}
}