package dice;


public class Dice {
	
	private int currentValue; // private, damit man von andere Klassen nicht gewechselt werdne können.
	private RandomNumberGenerator randomGenerator;
	
	public Dice() {
		currentValue = 6;
		randomGenerator = new RandomNumberGenerator();
	}

	public Dice(int seed) {
		currentValue = 6;
		randomGenerator = new RandomNumberGenerator(seed);
	}

	// gibt immer sechs
	public int throwAlwaysSix() {
		currentValue = 6;
		return currentValue;
	}

	// letzten Wert +1
	public int throwNextValue() {
		currentValue = currentValue + 1;
		if (currentValue > 6) {
			currentValue = 1;
		}
		return currentValue;
	}

	public int throwRandomValue() {
		currentValue = randomGenerator.nextInt(6) + 1;
		return currentValue;
	}
}	
