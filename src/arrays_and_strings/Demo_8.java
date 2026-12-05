package arrays_and_strings;

//Count vowels in a string
public class Demo_8 {
	public static void main(String[] args) {
		String str = "Programming";
		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			char ch = Character.toLowerCase(str.charAt(i));
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				count++;
			}
		}
		System.out.println("Vowel count = " + count);
	}
}
