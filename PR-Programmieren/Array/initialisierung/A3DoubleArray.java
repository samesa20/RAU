package initialisierung;

public class A3DoubleArray {

	public static void main(String[] args) {
		double[] doubles = new double[12];
		
		for (int i = 0; i < doubles.length; i++) {
			int value = 12 - i;
			//Int wird zu Double umgewandelt
			doubles[i] = Double.parseDouble(value + "." + value);
			System.out.println(doubles[i]);
		}
		
	}
}