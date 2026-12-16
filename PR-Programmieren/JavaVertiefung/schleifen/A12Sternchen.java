package schleifen;

public class A12Sternchen {
	public static void main(String[] args) {
		for(int sternchen = 0; sternchen <= 7; sternchen=sternchen+2 )
			System.out.println("***");
		
		for(int sternchen = 10; sternchen < 0; sternchen++)
			System.out.println("**");
	}
}
