package schleifen;

public class A13ForSchleifen {
	public static void main(String[] args) {
		twentiethCenturyDecades();
	}
	
	public static void twentiethCenturyDecades() {
		for (int decade = 1900; decade <= 1990; decade += 10) {
			System.out.println(decade);
		}
	}
}
