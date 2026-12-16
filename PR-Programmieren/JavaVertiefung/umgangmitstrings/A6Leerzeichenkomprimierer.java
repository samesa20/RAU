package umgangmitstrings;

public class A6Leerzeichenkomprimierer {
	public static void main(String[] args) {
		System.out.println(compressSpace("a b c"));      
		System.out.println(compressSpace("a  b   c"));    
		System.out.println(compressSpace("Hallo     Welt")); 
	}

	static String compressSpace(String s) {
		String result = "";
		int spaceCount = 0;

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);

			if (c == ' ') {
				spaceCount++;
				if (spaceCount <= 2) {
					result = result + c;
				}
			} else {
				spaceCount = 0;
				result = result + c;
			}
		}

		return result;
	}
}
