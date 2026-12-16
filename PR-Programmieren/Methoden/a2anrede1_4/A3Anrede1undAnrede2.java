package a2anrede1_4;

public class A3Anrede1undAnrede2 {

	public static void main(String[] args) {
		anrede1();
		anrede2(0);
		anrede2(4);

	}
	
	public static void anrede1() {
		System.out.println("Guten Tag der Herr");
	}
	
	public static void anrede2(int wert) {
		if (wert == 0) {
			System.out.println("Guten Tag der Herr");
		}else {
			System.out.println("Guten Tag die Dame");
		}
	}

}
