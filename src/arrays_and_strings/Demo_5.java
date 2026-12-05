package arrays_and_strings;

//Count even and odd numbers in an array
public class Demo_5 {
	public static void main(String[] args) {
		int[] arr = { 10, 21, 30, 41, 50 };
		int even = 0;
		int odd = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				even++;
			} else {
				odd++;
			}
		}
		System.out.println("Even count = " + even);
		System.out.println("Odd count = " + odd);
	}
}
