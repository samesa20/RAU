package initialisierung;

public class A5AlphabetChars {

	public static void main(String[] args) {
		String[] alphabetChars = new String[26];
		
		for(int i = 0; i <= alphabetChars.length; i++) {
			char letters = (char) (97 + i);
			//wandelt es im String um
			alphabetChars[i] = String.valueOf(letters);
	
			System.out.println(alphabetChars[i]);
		}
	}

}
