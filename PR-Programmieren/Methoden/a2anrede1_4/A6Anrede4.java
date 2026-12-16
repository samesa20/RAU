package a2anrede1_4;

public class A6Anrede4 {

	public static void main(String[] args) {
		int error = anrede4(1);
		if (error == 1) {
			System.out.println("Für diesen Wert gibt es keine Anrede");
		}
	}
	
	
	public static int anrede4(int value) {
		if(value == 0) {
			System.out.println("Guten Tag der Herr");
			return 0;
		}else if (value == 1) {
			System.out.println("Guten Tag die Dame");
			return 0;
		}else {
			return 1;
		}
	}

}
