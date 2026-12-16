package initialisierung;

public class A6ZweiArrays {

	public static void main(String[] args) {
		int[] numbers1 = new int[5];
		int[] numbers2 = new int[5];
		int[] numbers3 = new int[10];
		
		for (int i = 0; i < numbers1.length; i++) {
			numbers1[i] = i + 1;
			System.out.println("numbers1 : " + numbers1[i]);
		}
		System.out.println();
		
		for (int j = 0; j < numbers2.length; j++) {
			numbers2[j] = 6 + j;
			System.out.println("numbers2 : " + numbers2[j]);
		}
		System.out.println();
		
		for (int x = 0; x < numbers1.length; x++) {
			numbers3[x] = numbers1[x];
			System.out.println("numbers3 : " + numbers3[x]);
			
		}
		for (int y = 0; y < numbers2.length; y++) {
			numbers3[y] = numbers2[y];
			System.out.println("numbers3 : " + numbers3[y]);
		}
	}
}
