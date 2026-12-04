package loops;

//Count digits in a number
public class Demo_8 {
	public static void main(String[] args) {
		int num = 3464387;
		int count = 0;
		while (num != 0) {
			num /= 10;
			count++;
		}
		System.out.println("Number of digits= " + count);
	}
}
