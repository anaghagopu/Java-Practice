package arrays_and_strings;

//Frequency of a character in a string
public class Demo_12 {
	public static void main(String[] args) {
		String str = "programming";
		char search = 'g';
		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == search) {
				count++;
			}
		}
		System.out.println("Frequency = " + count);
	}
}
