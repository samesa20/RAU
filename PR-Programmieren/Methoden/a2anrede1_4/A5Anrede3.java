package a2anrede1_4;

public class A5Anrede3 {

	public static void main(String[] args) {
		anrede3(0);
		anrede3(1);
		anrede3(2);
	}
	
	public static void anrede3(int wert) {
		if(wert == 0) {
			System.out.println("Guten Tag der Herr");
		}else if (wert == 1) {
			System.out.println("Guten Tag die Dame");
		}else {
			System.out.println("Für diese Wert gibt keine anrede");
		}
	}

}
