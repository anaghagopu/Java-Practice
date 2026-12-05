package arrays_and_strings;

//Smallest element in an array
public class Demo_4 {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		int smallest = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < smallest) {
				smallest = arr[i];
			}
		}
		System.out.println("Smallest = " + smallest);
	}
}
