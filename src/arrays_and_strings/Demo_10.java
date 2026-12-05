package arrays_and_strings;

//Check whether a string is a palindrome
public class Demo_10 {
	public static void main(String[] args) {
		String str = "Racecar";
		String reverse = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			reverse = reverse + str.charAt(i);
		}
		if (str.equalsIgnoreCase(reverse)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not a palindrome");
		}
	}
}
