package umgangmitstrings;

public class A1ZugriffAufBestimmmteZeichen {
	public static void main(String[] args) {
		speekLikeAChinese("Programmieren macht Spass");
	}
	
	public static void speekLikeAChinese(String s) {
		String result = s.replace('r', 'l').replace('R', 'L');
		System.out.println(result);
	}
	
}
