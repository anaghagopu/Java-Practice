package arrays_and_strings;

//Count words in sentence
public class Demo_11 {
	public static void main(String[] args) {
		String str = "Java is easy to learn";
		str = str.trim();
		int count;
		if (str.isEmpty()) {
			count = 0;
		} else {
			count = str.split("\\s+").length;
		}
		System.out.println("Word count = " + count);
	}
}
