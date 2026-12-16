package umgangmitstrings;

public class A2VokaleEntfernen {
	public static void main(String[] args) {
		String text = "halllo waöslkdfj ";
		System.out.println(removeVovel(text));
	}
	public static String removeVovel(String s) {
		return s.replaceAll("[aeiouAEIOUäöüÄÖÜ]", "");
	}
}

