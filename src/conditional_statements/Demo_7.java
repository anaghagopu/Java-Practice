package conditional_statements;

//Vowel or consonant
public class Demo_7 {
	public static void main(String[] args) {
		char ch = 'g';
		if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
				|| ch == 'O' || ch == 'U') {
			System.out.println("Vowel");
		} else {
			System.out.println("Not a vowel");
		}
	}
}
