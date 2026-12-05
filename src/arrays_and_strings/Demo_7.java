package arrays_and_strings;

//Second largest element in an array
public class Demo_7 {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		int largest = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				second = largest;
				largest = arr[i];
			} else if (arr[i] > second && arr[i] != largest) {
				second = arr[i];
			}
		}
		if (second == Integer.MIN_VALUE) {
			System.out.println("Second largest does not exist");
		} else {
			System.out.println("Second largest = " + second);
		}
	}
}
