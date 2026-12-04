package loops;

//Sum of digits
public class Demo_9 {
	public static void main(String[] args) {
		int num = 576824;
		int sum = 0;
		while (num > 0) {
			int digit = num % 10;
			sum += digit;
			num /= 10;
		}
		System.out.println("Sum of digits= " + sum);
	}
}
